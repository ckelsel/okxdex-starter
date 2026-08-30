package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

import java.util.List;

@Data
public class SwapTx {

    private String from;

    private String to;

    private String data;

    private String gas;

    private String gasPrice;

    private String maxPriorityFeePerGas;

    private String value;

    private String maxSpendAmount;

    private String minReceiveAmount;

    private String slippage;

    private List<String> signatureData;
}
