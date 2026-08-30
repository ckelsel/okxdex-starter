package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

@Data
public class SolAccountMeta {
    private Boolean isSigner;
    private Boolean isWritable;
    private String pubkey;
}
