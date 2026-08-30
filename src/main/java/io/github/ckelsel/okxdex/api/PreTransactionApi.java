package io.github.ckelsel.okxdex.api;

import retrofit2.Call;
import retrofit2.http.*;
import io.github.ckelsel.okxdex.model.pretransaction.*;
import io.github.ckelsel.okxdex.model.pretransaction.dto.GasLimitRequest;
import io.github.ckelsel.okxdex.model.pretransaction.dto.SimulationRequest;

import java.util.List;

public interface PreTransactionApi {

    @GET("/api/v6/dex/pre-transaction/supported/chain")
    Call<List<TxSupportedChain>> getPreTxSupportedChains();

    @GET("/api/v6/dex/pre-transaction/gas-price")
    Call<List<TxGasPrice>> getGasPrice(
            @Query("chainIndex") String chainIndex
    );

    @POST("/api/v6/dex/pre-transaction/gas-limit")
    @Headers("Content-Type: application/json")
    Call<List<GasLimit>> getGasLimit(@Body GasLimitRequest request);

    @POST("/api/v6/dex/pre-transaction/simulate")
    @Headers("Content-Type: application/json")
    Call<List<TxSimulation>> simulateTransaction(@Body SimulationRequest request);

    @POST("/api/v6/dex/pre-transaction/broadcast-transaction")
    Call<List<BroadcastResult>> broadcastTransaction(@Body BroadcastRequest body);

    @GET("/api/v6/dex/post-transaction/orders")
    Call<List<Orders>> orderList(
            @Query("address") String address,
            @Query("chainIndex") String chainIndex,
            @Query("txStatus") String txStatus,
            @Query("orderId") String orderId,
            @Query("cursor") String cursor,
            @Query("limit") String limit
    );
}
