package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

@Data
public class SwapTxSol {

    private String from;

    private String to;

    private String minReceiveAmount;

    private String slippage;
}
