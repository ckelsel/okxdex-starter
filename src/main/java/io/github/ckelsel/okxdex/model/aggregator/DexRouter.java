package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;

import java.util.List;

@Data
public class DexRouter {

    private String router;

    private String routerPercent;

    private List<SubRouter> subRouterList;
}
