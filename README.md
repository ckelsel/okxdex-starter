# OKX DEX Spring Boot Starter

A standalone Java client and Spring Boot auto-configuration for the OKX DEX API. The project targets Java 17 and Spring Boot 3 and has no dependency on TrendX artifacts.

This is an independent community project and is not affiliated with or endorsed by OKX.

## Features

- Signed OKX DEX requests through OkHttp and Retrofit
- Spring Boot configuration properties and auto-configuration
- Aggregator and pre-transaction service facades
- Standard OKX response-envelope unwrapping
- Configurable timeouts and opt-in HTTP logging

## Requirements

- Java 17 or later
- Maven
- Spring Boot 3 when using auto-configuration

## Build from source

The artifact is not published to Maven Central yet. Install the snapshot into your local Maven repository:

```bash
mvn clean install
```

Then add it to a Maven project:

```xml
<dependency>
    <groupId>io.github.ckelsel</groupId>
    <artifactId>okxdex-spring-boot-starter</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

## Spring Boot configuration

Provide all three credentials to activate auto-configuration:

```yaml
okx:
  base-url: https://web3.okx.com
  api-key: ${OKX_API_KEY}
  secret-key: ${OKX_SECRET_KEY}
  passphrase: ${OKX_PASSPHRASE}
  connect-timeout-ms: 3000
  read-timeout-ms: 5000
  write-timeout-ms: 5000
  http-log-level: NONE
```

Inject either service facade into an application component:

```java
import io.github.ckelsel.okxdex.service.AggregatorService;
import org.springframework.stereotype.Service;

@Service
public class ChainService {
    private final AggregatorService aggregatorService;

    public ChainService(AggregatorService aggregatorService) {
        this.aggregatorService = aggregatorService;
    }
}
```

Auto-configuration stays inactive when any credential is missing. This lets applications include the dependency without creating a partially configured signed client.

## Manual client creation

The Spring application context is optional for client construction:

```java
import io.github.ckelsel.okxdex.autoconfigure.OkxClientConfig;
import io.github.ckelsel.okxdex.client.OkxClientFactory;
import io.github.ckelsel.okxdex.service.AggregatorService;
import io.github.ckelsel.okxdex.service.impl.AggregatorServiceImpl;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

OkxClientConfig config = new OkxClientConfig();
config.setApiKey(System.getenv("OKX_API_KEY"));
config.setSecretKey(System.getenv("OKX_SECRET_KEY"));
config.setPassphrase(System.getenv("OKX_PASSPHRASE"));

OkHttpClient httpClient = OkxClientFactory.buildHttpClient(config);
Retrofit retrofit = OkxClientFactory.buildRetrofit(config, httpClient);
AggregatorService service = new AggregatorServiceImpl(retrofit);
```

## Error handling

Service methods throw `IOException` for transport failures. Non-successful HTTP responses and non-zero OKX business codes are exposed as `OkxException`, which includes the HTTP status and OKX error code.

## Security notes

- Keep credentials in environment variables or a secret manager. Never commit them.
- HTTP logging defaults to `NONE`.
- Higher logging levels can expose request bodies and sensitive transaction data. Enable them only in controlled development environments.
- The test suite uses a local mock server and does not require live OKX credentials.

## Build verification

```bash
mvn clean verify
```

The build creates the starter JAR under `target/`.

## License

Licensed under the [Apache License, Version 2.0](LICENSE).
