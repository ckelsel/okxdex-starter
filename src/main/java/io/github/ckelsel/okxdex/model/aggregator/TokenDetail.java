package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

@Data
public class TokenDetail {
    private String tokenContractAddress;
    private String tokenSymbol;

    private String tokenUnitPrice;

    private String decimal;

    private Boolean isHoneyPot;

    private String taxRate;
}
