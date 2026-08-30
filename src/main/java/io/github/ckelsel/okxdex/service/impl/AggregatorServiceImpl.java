package io.github.ckelsel.okxdex.service.impl;

import io.github.ckelsel.okxdex.api.AggregatorApi;
import io.github.ckelsel.okxdex.model.aggregator.*;
import io.github.ckelsel.okxdex.service.AggregatorService;
import retrofit2.Retrofit;

import java.io.IOException;
import java.util.List;

public class AggregatorServiceImpl implements AggregatorService {

    private final AggregatorApi api;

    public AggregatorServiceImpl(Retrofit retrofit) {
        this.api = retrofit.create(AggregatorApi.class);
    }

    @Override
    public List<SupportedChain> getSupportedChains(String chainIndex) throws IOException {
        return api.getSupportedChains(chainIndex).execute().body();
    }

    @Override
    public List<TokenInfo> getAllTokens(String chainIndex) throws IOException {
        require(chainIndex, "chainIndex");

        return api.getAllTokens(chainIndex).execute().body();
    }

    @Override
    public List<LiquidityInfo> getLiquidity(String chainIndex) throws IOException {
        require(chainIndex, "chainIndex");

        return api.getLiquidity(chainIndex).execute().body();
    }

    @Override
    public ApproveTransaction getApproveTransaction(String chainIndex, String tokenContractAddress, String approveAmount) throws IOException {
        require(chainIndex, "chainIndex");
        require(tokenContractAddress, "tokenContractAddress");
        require(approveAmount, "approveAmount");

        return api.getApproveTransaction(chainIndex, tokenContractAddress, approveAmount)
                .execute()
                .body();
    }

    @Override
    public List<Quote> getQuote(
            String chainIndex,
            String amount,
            String swapMode,
            String fromTokenAddress,
            String toTokenAddress,
            String dexIds,
            Boolean directRoute,
            String priceImpactProtectionPercent,
            String feePercent
    ) throws IOException {
        require(chainIndex, "chainIndex");
        require(amount, "amount");
        require(swapMode, "swapMode");
        require(fromTokenAddress, "fromTokenAddress");
        require(toTokenAddress, "toTokenAddress");

        return api.getQuote(
                chainIndex,
                amount,
                swapMode,
                fromTokenAddress,
                toTokenAddress,
                dexIds,
                directRoute,
                priceImpactProtectionPercent,
                feePercent
        ).execute().body();
    }

    @Override
    public SwapInstruction getSwapInstruction(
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
    ) throws IOException {
        require(chainIndex, "chainIndex");
        require(amount, "amount");
        require(fromTokenAddress, "fromTokenAddress");
        require(toTokenAddress, "toTokenAddress");
        require(slippagePercent, "slippage");
        require(userWalletAddress, "userWalletAddress");

        return api.getSwapInstruction(
                chainIndex,
                amount,
                fromTokenAddress,
                toTokenAddress,
                slippagePercent,
                autoSlippage,
                maxAutoSlippagePercent,
                userWalletAddress,
                swapReceiverAddress,
                feePercent,
                fromTokenReferrerWalletAddress,
                toTokenReferrerWalletAddress,
                positiveSlippagePercent,
                positiveSlippageFeeAddress,
                dexIds,
                excludeDexIds,
                disableRFQ,
                directRoute,
                priceImpactProtectionPercent,
                computeUnitPrice,
                computeUnitLimit
        ).execute().body();
    }

    @Override
    public List<SwapResult> getSwap(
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
    ) throws IOException {

        require(chainIndex, "chainIndex");
        require(amount, "amount");
        require(swapMode, "swapMode");
        require(fromTokenAddress, "fromTokenAddress");
        require(toTokenAddress, "toTokenAddress");
        require(slippagePercent, "slippage");
        require(userWalletAddress, "userWalletAddress");

        return api.getSwap(
                chainIndex,
                amount,
                swapMode,
                fromTokenAddress,
                toTokenAddress,
                slippagePercent,
                userWalletAddress,
                swapReceiverAddress,
                feePercent,
                fromTokenReferrerWalletAddress,
                toTokenReferrerWalletAddress,
                positiveSlippagePercent,
                positiveSlippageFeeAddress,
                gaslimit,
                gasLevel,
                dexIds,
                excludeDexIds,
                disableRFQ,
                directRoute,
                priceImpactProtectionPercent,
                callDataMemo,
                computeUnitPrice,
                computeUnitLimit,
                tips,
                autoSlippage,
                maxAutoslippagePercent
        ).execute().body();
    }

    @Override
    public TxHistory getHistory(String chainIndex,
                                String txHash,
                                Boolean isFromMyProject) throws IOException {
        require(chainIndex, "chainIndex");
        require(txHash, "txHash");

        return api.getHistory(chainIndex, txHash, isFromMyProject)
                .execute()
                .body();
    }

    private static void require(String v, String name) {
        if (v == null || v.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " is required");
        }
    }
}
