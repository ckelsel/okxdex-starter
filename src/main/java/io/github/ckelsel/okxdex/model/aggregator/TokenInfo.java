package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

@Data
public class TokenInfo {

    private String decimals;

    private String tokenContractAddress;

    private String tokenLogoUrl;

    private String tokenName;

    private String tokenSymbol;
}
