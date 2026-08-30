package io.github.ckelsel.okxdex.service;

import io.github.ckelsel.okxdex.model.aggregator.*;
import retrofit2.http.Query;

import java.io.IOException;
import java.util.List;

public interface AggregatorService {

    List<SupportedChain> getSupportedChains(String chainIndex) throws IOException;

    List<TokenInfo> getAllTokens(String chainIndex) throws IOException;

    List<LiquidityInfo> getLiquidity(String chainIndex) throws IOException;

    ApproveTransaction getApproveTransaction(
            @Query("chainIndex") String chainIndex,
            @Query("tokenContractAddress") String tokenContractAddress,
            @Query("approveAmount") String approveAmount
    ) throws IOException;

    @SuppressWarnings("ParameterNumber")
    List<Quote> getQuote(
            @Query("chainIndex") String chainIndex,
            @Query("amount") String amount,
            @Query("swapMode") String swapMode,
            @Query("fromTokenAddress") String fromTokenAddress,
            @Query("toTokenAddress") String toTokenAddress,
            @Query("dexIds") String dexIds,
            @Query("directRoute") Boolean directRoute,
            @Query("priceImpactProtectionPercent") String priceImpactProtectionPercent,
            @Query("feePercent") String feePercent
    ) throws IOException;

    @SuppressWarnings("ParameterNumber")
    SwapInstruction getSwapInstruction(
            String chainIndex,
            String amount,
            String fromTokenAddress,
            String toTokenAddress,
            String slippagePercent,
            Boolean autoSlippage,
            String maxAutoSlippagePercent,
            String userWalletAddress,
            String swapReceiverAddress,
            String feePercent,
            String fromTokenReferrerWalletAddress,
            String toTokenReferrerWalletAddress,
            String positiveSlippagePercent,
            String positiveSlippageFeeAddress,
            String dexIds,
            String excludeDexIds,
            String disableRFQ,
            Boolean directRoute,
            String priceImpactProtectionPercent,
            String computeUnitPrice,
            String computeUnitLimit
    ) throws IOException;

    @SuppressWarnings("ParameterNumber")
    List<SwapResult> getSwap(
            String chainIndex,
            String amount,
            String swapMode,
            String fromTokenAddress,
            String toTokenAddress,
            String slippagePercent,
            String userWalletAddress,
            String swapReceiverAddress,
            String feePercent,
            String fromTokenReferrerWalletAddress,
            String toTokenReferrerWalletAddress,
            String positiveSlippagePercent,
            String positiveSlippageFeeAddress,
            String gaslimit,
            String gasLevel,
            String dexIds,
            String excludeDexIds,
            String disableRFQ,
            Boolean directRoute,
            String priceImpactProtectionPercent,
            String callDataMemo,
            String computeUnitPrice,
            String computeUnitLimit,
            String tips,
            Boolean autoSlippage,
            String maxAutoslippagePercent
    ) throws IOException;

    TxHistory getHistory(String chainIndex,
                         String txHash,
                         Boolean isFromMyProject) throws IOException;

}
