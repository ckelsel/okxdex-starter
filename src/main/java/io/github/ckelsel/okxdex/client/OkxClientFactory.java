package io.github.ckelsel.okxdex.client;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.ckelsel.okxdex.adapter.EnvelopeCallAdapterFactory;
import io.github.ckelsel.okxdex.autoconfigure.OkxClientConfig;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.time.Duration;
import java.util.Objects;

/** Builds standalone OkHttp and Retrofit clients from {@link OkxClientConfig}. */
public final class OkxClientFactory {
    private OkxClientFactory() {
    }

    public static OkHttpClient buildHttpClient(OkxClientConfig cfg) {
        Objects.requireNonNull(cfg, "cfg is required");
        requirePositive(cfg.getConnectTimeoutMs(), "connectTimeoutMs");
        requirePositive(cfg.getReadTimeoutMs(), "readTimeoutMs");
        requirePositive(cfg.getWriteTimeoutMs(), "writeTimeoutMs");
        requireText(cfg.getApiKey(), "apiKey");
        requireText(cfg.getSecretKey(), "secretKey");
        requireText(cfg.getPassphrase(), "passphrase");

        OkHttpClient.Builder builder = new OkHttpClient.Builder()
                .connectTimeout(Duration.ofMillis(cfg.getConnectTimeoutMs()))
                .readTimeout(Duration.ofMillis(cfg.getReadTimeoutMs()))
                .writeTimeout(Duration.ofMillis(cfg.getWriteTimeoutMs()))
                .addInterceptor(new OkxSignInterceptor(cfg.getApiKey(), cfg.getSecretKey(), cfg.getPassphrase()));

        HttpLoggingInterceptor.Level logLevel = cfg.getHttpLogLevel();
        if (logLevel != null && logLevel != HttpLoggingInterceptor.Level.NONE) {
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(logLevel);
            builder.interceptors().add(0, logging);
        }

        return builder.build();
    }

    public static Retrofit buildRetrofit(OkxClientConfig cfg, OkHttpClient client) {
        Objects.requireNonNull(cfg, "cfg is required");
        Objects.requireNonNull(client, "client is required");
        requireText(cfg.getBaseUrl(), "baseUrl");

        ObjectMapper objectMapper = new ObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .enable(DeserializationFeature.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT);

        return new Retrofit.Builder()
                .baseUrl(cfg.getBaseUrl())
                .client(client)
                .addConverterFactory(JacksonConverterFactory.create(objectMapper))
                .addCallAdapterFactory(new EnvelopeCallAdapterFactory())
                .build();
    }

    private static void requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " is required");
        }
    }

    private static void requirePositive(int value, String name) {
        if (value <= 0) {
            throw new IllegalArgumentException(name + " must be greater than zero");
        }
    }
}
