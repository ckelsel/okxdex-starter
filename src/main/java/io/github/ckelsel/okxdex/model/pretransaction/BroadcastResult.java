package io.github.ckelsel.okxdex.model.pretransaction;

import lombok.Data;

@Data
public class BroadcastResult {
    private String orderId;
    private String txHash;
}