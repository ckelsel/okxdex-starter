package io.github.ckelsel.okxdex.client;

import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;

/** Adds the authentication headers required by the OKX DEX API. */
public class OkxSignInterceptor implements Interceptor {
    private final String apiKey;
    private final String secretKey;
    private final String passphrase;

    public OkxSignInterceptor(String apiKey, String secretKey, String passphrase) {
        this.apiKey = requireText(apiKey, "apiKey");
        this.secretKey = requireText(secretKey, "secretKey");
        this.passphrase = requireText(passphrase, "passphrase");
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request req = chain.request();

        final String ts;
        final String method;
        final String pathWithQuery;
        final String bodyStr;
        try {
            ts = Instant.now().truncatedTo(ChronoUnit.SECONDS).toString();
            method = req.method();
            HttpUrl url = req.url();
            pathWithQuery = url.encodedPath() + (url.encodedQuery() != null ? "?" + url.encodedQuery() : "");
            bodyStr = ("POST".equals(method) && req.body() != null) ? bufferBody(req.body()) : "";
        } catch (Exception e) {
            throw new IOException("OKX signing pre-hash build failed", e);
        }

        final String sign;
        try {
            String payload = ts + method + pathWithQuery + bodyStr;
            sign = hmacBase64(payload, secretKey);
        } catch (Exception e) {
            throw new IOException("OKX signing failed", e);
        }

        Request signed = req.newBuilder()
                .header("OK-ACCESS-KEY", apiKey)
                .header("OK-ACCESS-SIGN", sign)
                .header("OK-ACCESS-TIMESTAMP", ts)
                .header("OK-ACCESS-PASSPHRASE", passphrase)
                .build();
        return chain.proceed(signed);
    }

    private static String bufferBody(RequestBody body) throws IOException {
        Buffer buffer = new Buffer();
        body.writeTo(buffer);
        return buffer.readString(StandardCharsets.UTF_8);
    }

    private static String hmacBase64(String payload, String secret) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        return Base64.getEncoder().encodeToString(mac.doFinal(payload.getBytes(StandardCharsets.UTF_8)));
    }

    private static String requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " is required");
        }
        return value;
    }
}
