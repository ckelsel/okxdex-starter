package io.github.ckelsel.okxdex;

import io.github.ckelsel.okxdex.model.aggregator.SupportedChain;
import io.github.ckelsel.okxdex.service.AggregatorService;
import io.github.ckelsel.okxdex.service.impl.AggregatorServiceImpl;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import retrofit2.Retrofit;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class StandaloneClientSmokeTest {

    private MockWebServer server;

    @BeforeEach
    void startServer() throws IOException {
        server = new MockWebServer();
        server.start();
    }

    @AfterEach
    void stopServer() throws IOException {
        server.shutdown();
    }

    @Test
    void completesAStandaloneSignedServiceCall() throws Exception {
        server.enqueue(new MockResponse()
                .setHeader("Content-Type", "application/json")
                .setBody("""
                        {
                          "code": "0",
                          "msg": "",
                          "data": [
                            {"chainIndex": "1", "chainName": "Ethereum"}
                          ]
                        }
                        """));

        Retrofit retrofit = TestClientSupport.retrofit(server);
        AggregatorService service = new AggregatorServiceImpl(retrofit);

        List<SupportedChain> chains = service.getSupportedChains(null);

        assertEquals(1, chains.size());
        assertEquals("1", chains.get(0).getChainIndex());
        assertEquals("Ethereum", chains.get(0).getChainName());

        RecordedRequest request = server.takeRequest(1, TimeUnit.SECONDS);
        assertNotNull(request);
        assertEquals("/api/v6/dex/aggregator/supported/chain", request.getPath());
        assertEquals("test-api-key", request.getHeader("OK-ACCESS-KEY"));
        assertNotNull(request.getHeader("OK-ACCESS-SIGN"));
        assertNotNull(request.getHeader("OK-ACCESS-TIMESTAMP"));
        assertEquals("test-passphrase", request.getHeader("OK-ACCESS-PASSPHRASE"));
    }
}
