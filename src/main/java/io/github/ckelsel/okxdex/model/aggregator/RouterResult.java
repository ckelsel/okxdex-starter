package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

import java.util.List;

@Data
public class RouterResult {
    private String chainIndex;
    private String chainId;

    private String fromTokenAmount;
    private String toTokenAmount;
    private String tradeFee;                 // USD
    private String estimateGasFee;

    private List<DexRouter> dexRouterList;

    private TokenDetail fromToken;
    private TokenDetail toToken;

    private String priceImpactPercentage;
    private String swapMode;

    private List<QuoteCompare> quoteCompareList;
}
