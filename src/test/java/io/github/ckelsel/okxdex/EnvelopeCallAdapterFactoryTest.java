package io.github.ckelsel.okxdex;

import io.github.ckelsel.okxdex.adapter.OkxException;
import io.github.ckelsel.okxdex.api.AggregatorApi;
import io.github.ckelsel.okxdex.model.aggregator.SupportedChain;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EnvelopeCallAdapterFactoryTest {

    private MockWebServer server;
    private AggregatorApi api;

    @BeforeEach
    void setUp() throws IOException {
        server = new MockWebServer();
        server.start();
        api = TestClientSupport.retrofit(server).create(AggregatorApi.class);
    }

    @AfterEach
    void tearDown() throws IOException {
        server.shutdown();
    }

    @Test
    void exposesBusinessErrorsForSynchronousCalls() {
        server.enqueue(jsonResponse(200, """
                {"code":"50011","msg":"Rate limit exceeded","data":[]}
                """));

        OkxException error = assertThrows(
                OkxException.class,
                () -> api.getSupportedChains(null).execute()
        );

        assertEquals(200, error.getHttpStatus());
        assertEquals(50011, error.getCode());
        assertEquals("Rate limit exceeded", error.getMessage());
    }

    @Test
    void routesAsynchronousBusinessErrorsToOnFailure() throws Exception {
        server.enqueue(jsonResponse(200, """
                {"code":"50011","msg":"Rate limit exceeded","data":[]}
                """));
        CountDownLatch completed = new CountDownLatch(1);
        AtomicReference<Throwable> failure = new AtomicReference<>();

        api.getSupportedChains(null).enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<List<SupportedChain>> call, Response<List<SupportedChain>> response) {
                completed.countDown();
            }

            @Override
            public void onFailure(Call<List<SupportedChain>> call, Throwable error) {
                failure.set(error);
                completed.countDown();
            }
        });

        assertTrue(completed.await(2, TimeUnit.SECONDS));
        OkxException error = assertInstanceOf(OkxException.class, failure.get());
        assertEquals(50011, error.getCode());
    }

    private static MockResponse jsonResponse(int status, String body) {
        return new MockResponse()
                .setResponseCode(status)
                .setHeader("Content-Type", "application/json")
                .setBody(body);
    }
}
