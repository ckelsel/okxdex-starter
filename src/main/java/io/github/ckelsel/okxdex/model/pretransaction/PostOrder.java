package io.github.ckelsel.okxdex.model.pretransaction;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PostOrder {

    private String chainIndex;

    private String address;

    private String orderId;

    private String txHash;

    private String failReason;

    @JsonAlias({"txStatus", "txstatus"})
    private String txStatus;
}