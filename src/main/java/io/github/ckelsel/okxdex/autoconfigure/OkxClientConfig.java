package io.github.ckelsel.okxdex.autoconfigure;

import lombok.Data;
import okhttp3.logging.HttpLoggingInterceptor;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/** Configuration properties for the OKX DEX client. */
@Data
@ConfigurationProperties(prefix = OkxClientConfig.PREFIX)
public class OkxClientConfig {
    public static final String PREFIX = "okx";

    private String baseUrl = "https://web3.okx.com";
    private String apiKey;
    private String secretKey;
    private String passphrase;
    private int connectTimeoutMs = 3000;
    private int readTimeoutMs = 5000;
    private int writeTimeoutMs = 5000;
    private HttpLoggingInterceptor.Level httpLogLevel = HttpLoggingInterceptor.Level.NONE;
    private Map<String, ChainFeeConfig> chains = new HashMap<>();

    /** Optional fee settings for a chain. */
    @Data
    public static class ChainFeeConfig {
        private String feeAddress;
        private BigDecimal feePercent;
        private BigDecimal positiveSlippagePercent;
    }

    public void setChains(Map<String, ChainFeeConfig> chains) {
        if (chains != null) {
            this.chains = new HashMap<>();
            chains.forEach((key, value) -> {
                if (key != null) {
                    this.chains.put(key.toLowerCase(Locale.ROOT), value);
                }
            });
        } else {
            this.chains = new HashMap<>();
        }
    }

    /** Returns the case-insensitive fee configuration for a chain name or number. */
    public ChainFeeConfig getChain(String chainNo) {
        return chainNo == null ? null : chains.get(chainNo.toLowerCase(Locale.ROOT));
    }
}
