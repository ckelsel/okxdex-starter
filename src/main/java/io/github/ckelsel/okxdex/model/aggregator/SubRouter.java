package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

import java.util.List;

@Data
public class SubRouter {

    private List<DexProtocol> dexProtocol;

    private TokenDetail fromToken;
    private TokenDetail toToken;
}
