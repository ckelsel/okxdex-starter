package io.github.ckelsel.okxdex.model.pretransaction;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class BroadcastRequest {

    private String signedTx;

    private String chainIndex;

    private String address;

    private String extraData;
}
