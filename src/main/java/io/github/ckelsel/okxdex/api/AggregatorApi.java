package io.github.ckelsel.okxdex.api;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import io.github.ckelsel.okxdex.model.aggregator.*;

public interface AggregatorApi {

    @GET("/api/v6/dex/aggregator/supported/chain")
    Call<List<SupportedChain>> getSupportedChains(
            @Query("chainIndex") String chainIndex
    );

    @GET("/api/v6/dex/aggregator/all-tokens")
    Call<List<TokenInfo>> getAllTokens(
            @Query("chainIndex") String chainIndex
    );

    @GET("/api/v6/dex/aggregator/get-liquidity")
    Call<List<LiquidityInfo>> getLiquidity(
            @Query("chainIndex") String chainIndex
    );

    @GET("/api/v6/dex/aggregator/approve-transaction")
    Call<ApproveTransaction> getApproveTransaction(
            @Query("chainIndex") String chainIndex,
            @Query("tokenContractAddress") String tokenContractAddress,
            @Query("approveAmount") String approveAmount
    );

    @SuppressWarnings("ParameterNumber")
    @GET("/api/v6/dex/aggregator/quote")
    Call<List<Quote>> getQuote(
            @Query("chainIndex") String chainIndex,
            @Query("amount") String amount,
            @Query("swapMode") String swapMode,
            @Query("fromTokenAddress") String fromTokenAddress,
            @Query("toTokenAddress") String toTokenAddress,
            @Query("dexIds") String dexIds,
            @Query("directRoute") Boolean directRoute,
            @Query("priceImpactProtectionPercent") String priceImpactProtectionPercent,
            @Query("feePercent") String feePercent
    );

    @SuppressWarnings("ParameterNumber")
    @GET("/api/v6/dex/aggregator/swap-instruction")
    Call<SwapInstruction> getSwapInstruction(
            @Query("chainIndex") String chainIndex,
            @Query("amount") String amount,
            @Query("fromTokenAddress") String fromTokenAddress,
            @Query("toTokenAddress") String toTokenAddress,
            @Query("slippagePercent") String slippagePercent,
            @Query("autoSlippage") Boolean autoSlippage,
            @Query("maxAutoSlippagePercent") String maxAutoSlippagePercent,
            @Query("userWalletAddress") String userWalletAddress,
            @Query("swapReceiverAddress") String swapReceiverAddress,
            @Query("feePercent") String feePercent,
            @Query("fromTokenReferrerWalletAddress") String fromTokenReferrerWalletAddress,
            @Query("toTokenReferrerWalletAddress") String toTokenReferrerWalletAddress,
            @Query("positiveSlippagePercent") String positiveSlippagePercent,
            @Query("positiveSlippageFeeAddress") String positiveSlippageFeeAddress,
            @Query("dexIds") String dexIds,
            @Query("excludeDexIds") String excludeDexIds,
            @Query("disableRFQ") String disableRFQ,
            @Query("directRoute") Boolean directRoute,
            @Query("priceImpactProtectionPercent") String priceImpactProtectionPercent,
            @Query("computeUnitPrice") String computeUnitPrice,
            @Query("computeUnitLimit") String computeUnitLimit
    );

    @SuppressWarnings("ParameterNumber")
    @GET("/api/v6/dex/aggregator/swap")
    Call<List<SwapResult>> getSwap(
            @Query("chainIndex") String chainIndex,
            @Query("amount") String amount,
            @Query("swapMode") String swapMode,
            @Query("fromTokenAddress") String fromTokenAddress,
            @Query("toTokenAddress") String toTokenAddress,
            @Query("slippagePercent") String slippagePercent,
            @Query("userWalletAddress") String userWalletAddress,
            @Query("swapReceiverAddress") String swapReceiverAddress,
            @Query("feePercent") String feePercent,
            @Query("fromTokenReferrerWalletAddress") String fromTokenReferrerWalletAddress,
            @Query("toTokenReferrerWalletAddress") String toTokenReferrerWalletAddress,
            @Query("positiveSlippagePercent") String positiveSlippagePercent,
            @Query("positiveSlippageFeeAddress") String positiveSlippageFeeAddress,
            @Query("gaslimit") String gaslimit,
            @Query("gasLevel") String gasLevel,
            @Query("dexIds") String dexIds,
            @Query("excludeDexIds") String excludeDexIds,
            @Query("disableRFQ") String disableRFQ,
            @Query("directRoute") Boolean directRoute,
            @Query("priceImpactProtectionPercent") String priceImpactProtectionPercent,
            @Query("callDataMemo") String callDataMemo,
            @Query("computeUnitPrice") String computeUnitPrice,
            @Query("computeUnitLimit") String computeUnitLimit,
            @Query("tips") String tips,
            @Query("autoSlippage") Boolean autoSlippage,
            @Query("maxAutoslippagePercent") String maxAutoslippagePercent
    );

    @GET("/api/v6/dex/aggregator/history")
    Call<TxHistory> getHistory(
            @Query("chainIndex") String chainIndex,
            @Query("txHash") String txHash,
            @Query("isFromMyProject") Boolean isFromMyProject
    );

}
