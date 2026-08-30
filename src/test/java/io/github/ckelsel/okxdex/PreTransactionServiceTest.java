package io.github.ckelsel.okxdex;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.ckelsel.okxdex.model.pretransaction.BroadcastExtraData;
import io.github.ckelsel.okxdex.service.PreTransactionService;
import io.github.ckelsel.okxdex.service.impl.PreTransactionServiceImpl;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PreTransactionServiceTest {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private MockWebServer server;
    private PreTransactionService service;

    @BeforeEach
    void setUp() throws IOException {
        server = new MockWebServer();
        server.start();
        service = new PreTransactionServiceImpl(TestClientSupport.retrofit(server));
    }

    @AfterEach
    void tearDown() throws IOException {
        server.shutdown();
    }

    @Test
    void serializesBroadcastExtraDataWithoutAnInternalJsonUtility() throws Exception {
        server.enqueue(new MockResponse()
                .setHeader("Content-Type", "application/json")
                .setBody("{\"code\":\"0\",\"msg\":\"\",\"data\":[]}"));
        BroadcastExtraData extraData = new BroadcastExtraData();
        extraData.setEnableMevProtection(true);
        extraData.setJitoSignedTx("signed-jito-transaction");

        service.broadcastTransaction("signed-transaction", "501", "wallet-address", extraData);

        RecordedRequest request = server.takeRequest(1, TimeUnit.SECONDS);
        assertNotNull(request);
        assertEquals("/api/v6/dex/pre-transaction/broadcast-transaction", request.getPath());

        JsonNode body = OBJECT_MAPPER.readTree(request.getBody().readUtf8());
        assertEquals("signed-transaction", body.get("signedTx").asText());
        assertEquals("501", body.get("chainIndex").asText());
        assertEquals("wallet-address", body.get("address").asText());

        JsonNode serializedExtraData = OBJECT_MAPPER.readTree(body.get("extraData").asText());
        assertTrue(serializedExtraData.get("enableMevProtection").asBoolean());
        assertEquals("signed-jito-transaction", serializedExtraData.get("jitoSignedTx").asText());
    }

}
