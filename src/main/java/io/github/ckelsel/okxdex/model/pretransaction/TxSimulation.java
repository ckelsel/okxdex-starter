package io.github.ckelsel.okxdex.model.pretransaction;

import lombok.Data;

import java.util.List;

@Data
public class TxSimulation {

    private String intention;

    private List<AssetChange> assetChange;

    private String gasUsed;

    private String failReason;

    private List<Risk> risks;

    @Data
    public static class AssetChange {

        private String assetType;

        private String name;

        private String symbol;

        private int decimals;

        private String address;

        private String imageUrl;

        private String rawValue;
    }

    @Data
    public static class Risk {

        private String address;

        private String addressType;
    }
}
