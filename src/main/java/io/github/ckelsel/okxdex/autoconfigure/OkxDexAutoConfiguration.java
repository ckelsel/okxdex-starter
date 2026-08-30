package io.github.ckelsel.okxdex.autoconfigure;

import io.github.ckelsel.okxdex.client.OkxClientFactory;
import io.github.ckelsel.okxdex.service.AggregatorService;
import io.github.ckelsel.okxdex.service.PreTransactionService;
import io.github.ckelsel.okxdex.service.impl.AggregatorServiceImpl;
import io.github.ckelsel.okxdex.service.impl.PreTransactionServiceImpl;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import retrofit2.Retrofit;

/** Auto-configures the signed Retrofit client and its service facades. */
@AutoConfiguration
@EnableConfigurationProperties(OkxClientConfig.class)
@ConditionalOnProperty(
        prefix = OkxClientConfig.PREFIX,
        name = {"api-key", "secret-key", "passphrase"}
)
public class OkxDexAutoConfiguration {

    @Bean("okxRetrofit")
    @ConditionalOnMissingBean(name = "okxRetrofit")
    public Retrofit okxRetrofit(OkxClientConfig cfg) {
        return OkxClientFactory.buildRetrofit(cfg, OkxClientFactory.buildHttpClient(cfg));
    }

    @Bean
    @ConditionalOnMissingBean
    public AggregatorService aggregatorService(@Qualifier("okxRetrofit") Retrofit retrofit) {
        return new AggregatorServiceImpl(retrofit);
    }

    @Bean
    @ConditionalOnMissingBean
    public PreTransactionService preTransactionService(@Qualifier("okxRetrofit") Retrofit retrofit) {
        return new PreTransactionServiceImpl(retrofit);
    }
}
