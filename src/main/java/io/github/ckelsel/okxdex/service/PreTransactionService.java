package io.github.ckelsel.okxdex.service;

import io.github.ckelsel.okxdex.model.pretransaction.*;

import java.io.IOException;
import java.util.List;

public interface PreTransactionService {

    List<TxSupportedChain> getSupportedChains() throws IOException;

    List<TxGasPrice> getGasPrice(String chainIndex) throws IOException;

    List<GasLimit> getGasLimit(
            String chainIndex,
            String fromAddress,
            String toAddress,
            String txAmount,
            Object inputData
    ) throws IOException;

    List<TxSimulation> simulateTransaction(
            String fromAddress,
            String toAddress,
            String chainIndex,
            String txAmount,
            Object inputData,
            String priorityFee,
            String gasPrice
    ) throws IOException;

    List<BroadcastResult> broadcastTransaction(
            String signedTx,
            String chainIndex,
            String address,
            BroadcastExtraData extraData
    ) throws IOException;

    List<Orders> orderList(
            String address,
            String chainIndex,
            String txStatus,
            String orderId,
            String cursor,
            String limit
    ) throws IOException;
}
