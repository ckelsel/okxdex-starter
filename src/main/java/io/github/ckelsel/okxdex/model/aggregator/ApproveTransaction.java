package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

@Data
public class ApproveTransaction {
    /** Call data */
    private String data;

    private String dexContractAddress;

    private String gasLimit;

    private String gasPrice;
}
