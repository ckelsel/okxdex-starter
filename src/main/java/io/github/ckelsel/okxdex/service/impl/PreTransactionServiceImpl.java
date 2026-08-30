package io.github.ckelsel.okxdex.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.ckelsel.okxdex.api.PreTransactionApi;
import io.github.ckelsel.okxdex.model.pretransaction.*;
import io.github.ckelsel.okxdex.model.pretransaction.dto.GasLimitRequest;
import io.github.ckelsel.okxdex.model.pretransaction.dto.SimulationRequest;
import io.github.ckelsel.okxdex.service.PreTransactionService;
import lombok.RequiredArgsConstructor;
import retrofit2.Retrofit;

import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
public class PreTransactionServiceImpl implements PreTransactionService {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private final PreTransactionApi api;

    public PreTransactionServiceImpl(Retrofit retrofit) {
        this.api = retrofit.create(PreTransactionApi.class);
    }

    private static void require(String v, String name) {
        if (v == null || v.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " is required");
        }
    }

    @Override
    public List<TxSupportedChain> getSupportedChains() throws IOException {
        return api.getPreTxSupportedChains().execute().body();
    }

    @Override
    public List<TxGasPrice> getGasPrice(String chainIndex) throws IOException {
        require(chainIndex, "chainIndex");

        return api.getGasPrice(chainIndex).execute().body();
    }

    @Override
    public List<GasLimit> getGasLimit(String chainIndex, String fromAddress, String toAddress, String txAmount, Object inputData) throws IOException {
        require(chainIndex, "chainIndex");
        require(fromAddress, "fromAddress");
        require(toAddress, "toAddress");

        GasLimitRequest.ExtJson ext = new GasLimitRequest.ExtJson();
        if (inputData != null) {
            ext.setInputData((String) inputData);
        }
        GasLimitRequest request = new GasLimitRequest(fromAddress, toAddress, chainIndex, txAmount, ext);

        return api.getGasLimit(request).execute().body();
    }

    @Override
    public List<TxSimulation> simulateTransaction(String fromAddress, String toAddress, String chainIndex, String txAmount, Object inputData, String priorityFee, String gasPrice) throws IOException {
        require(fromAddress, "fromAddress");
        require(toAddress, "toAddress");
        require(chainIndex, "chainIndex");

        SimulationRequest.ExtJson ext = new SimulationRequest.ExtJson();
        ext.setInputData((String) inputData);
        SimulationRequest request = new SimulationRequest(fromAddress, toAddress, chainIndex, txAmount, ext, priorityFee, gasPrice, true);

        return api.simulateTransaction(request).execute().body();
    }

    @Override
    public List<BroadcastResult> broadcastTransaction(
            String signedTx,
            String chainIndex,
            String address,
            BroadcastExtraData extraData
    ) throws IOException {
        require(signedTx, "signedTx");
        require(chainIndex, "chainIndex");
        require(address, "address");

        BroadcastRequest body = new BroadcastRequest();
        body.setSignedTx(signedTx);
        body.setChainIndex(chainIndex);
        body.setAddress(address);
        body.setExtraData(OBJECT_MAPPER.writeValueAsString(extraData));

        return api.broadcastTransaction(body).execute().body();
    }

    @Override
    public List<Orders> orderList(
            String address,
            String chainIndex,
            String txStatus,
            String orderId,
            String cursor,
            String limit
    ) throws IOException {
        require(address, "address");
        require(chainIndex, "chainIndex");
        return api.orderList(address, chainIndex, txStatus, orderId, cursor, limit)
                .execute()
                .body();
    }

}
