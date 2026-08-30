package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

@Data
public class QuoteCompare {
    private String dexName;
    private String dexLogo;
    private String tradeFee;
    private String amountOut;
    private String priceImpactPercentage;
}
