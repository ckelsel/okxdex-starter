package io.github.ckelsel.okxdex;

import io.github.ckelsel.okxdex.autoconfigure.OkxClientConfig;
import io.github.ckelsel.okxdex.client.OkxClientFactory;
import io.github.ckelsel.okxdex.client.OkxSignInterceptor;
import okhttp3.OkHttpClient;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OkxClientFactoryTest {

    @Test
    void disablesHttpLoggingByDefault() {
        OkHttpClient client = OkxClientFactory.buildHttpClient(config());

        assertEquals(1, client.interceptors().size());
        assertInstanceOf(OkxSignInterceptor.class, client.interceptors().get(0));
    }

    @Test
    void validatesCredentialsAndTimeoutsBeforeBuilding() {
        OkxClientConfig missingSecret = config();
        missingSecret.setSecretKey(" ");
        assertThrows(IllegalArgumentException.class,
                () -> OkxClientFactory.buildHttpClient(missingSecret));

        OkxClientConfig invalidTimeout = config();
        invalidTimeout.setReadTimeoutMs(0);
        assertThrows(IllegalArgumentException.class,
                () -> OkxClientFactory.buildHttpClient(invalidTimeout));
    }

    private static OkxClientConfig config() {
        OkxClientConfig config = new OkxClientConfig();
        config.setApiKey("test-key");
        config.setSecretKey("test-secret");
        config.setPassphrase("test-passphrase");
        return config;
    }
}
