package io.github.ckelsel.okxdex;

import io.github.ckelsel.okxdex.autoconfigure.OkxDexAutoConfiguration;
import io.github.ckelsel.okxdex.service.AggregatorService;
import io.github.ckelsel.okxdex.service.PreTransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import retrofit2.Retrofit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class OkxDexAutoConfigurationSmokeTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(OkxDexAutoConfiguration.class))
            .withPropertyValues(
                    "okx.base-url=https://web3.okx.com",
                    "okx.api-key=test-api-key",
                    "okx.secret-key=test-secret-key",
                    "okx.passphrase=test-passphrase"
            );

    @Test
    void createsTheClientAndServices() {
        contextRunner.run(context -> {
            assertNotNull(context.getBean("okxRetrofit", Retrofit.class));
            assertNotNull(context.getBean(AggregatorService.class));
            assertNotNull(context.getBean(PreTransactionService.class));
        });
    }

    @Test
    void backsOffWhenCredentialsAreMissing() {
        new ApplicationContextRunner()
                .withConfiguration(AutoConfigurations.of(OkxDexAutoConfiguration.class))
                .run(context -> {
                    assertFalse(context.containsBean("okxRetrofit"));
                    assertEquals(0, context.getBeansOfType(AggregatorService.class).size());
                    assertEquals(0, context.getBeansOfType(PreTransactionService.class).size());
                });
    }

}
