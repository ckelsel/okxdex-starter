package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

@Data
public class SwapResult {

    private RouterResult routerResult;

    private SwapTx tx;
}
