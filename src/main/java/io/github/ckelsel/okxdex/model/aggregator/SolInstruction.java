package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

import java.util.List;

@Data
public class SolInstruction {

    private String data;

    private List<SolAccountMeta> accounts;

    private String programId;
}
