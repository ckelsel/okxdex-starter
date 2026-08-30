package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

@Data
public class SupportedChain {

    private String chainIndex;

    private String chainId;

    private String chainName;

    private String dexTokenApproveAddress;
}
