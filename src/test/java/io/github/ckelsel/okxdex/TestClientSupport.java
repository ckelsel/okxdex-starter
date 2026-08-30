package io.github.ckelsel.okxdex;

import io.github.ckelsel.okxdex.autoconfigure.OkxClientConfig;
import io.github.ckelsel.okxdex.client.OkxClientFactory;
import okhttp3.mockwebserver.MockWebServer;
import retrofit2.Retrofit;

final class TestClientSupport {

    private TestClientSupport() {
    }

    static OkxClientConfig config(MockWebServer server) {
        OkxClientConfig config = new OkxClientConfig();
        config.setBaseUrl(server.url("/").toString());
        config.setApiKey("test-api-key");
        config.setSecretKey("test-secret-key");
        config.setPassphrase("test-passphrase");
        return config;
    }

    static Retrofit retrofit(MockWebServer server) {
        OkxClientConfig config = config(server);
        return OkxClientFactory.buildRetrofit(config, OkxClientFactory.buildHttpClient(config));
    }
}
