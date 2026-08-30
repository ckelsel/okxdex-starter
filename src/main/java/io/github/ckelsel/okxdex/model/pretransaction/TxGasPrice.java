package io.github.ckelsel.okxdex.model.pretransaction;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TxGasPrice {

    private String normal;

    private String min;

    private String max;

    @JsonAlias({"supportEip1559", "supporteip1559"})
    private Boolean supportEip1559;

    @JsonAlias({"eip1559Protocol", "erc1599Protocol"})
    private Eip1559Protocol eip1559Protocol;

    private PriorityFee priorityFee;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Eip1559Protocol {

        @JsonAlias({"suggestBaseFee", "baseFee"})
        private String suggestBaseFee;

        private String baseFee;

        private String safePriorityFee;
        private String proposePriorityFee;
        private String fastPriorityFee;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class PriorityFee {

        private String safePriorityFee;
        private String proposePriorityFee;
        private String fastPriorityFee;
        private String extremePriorityFee;
    }
}
