package io.github.ckelsel.okxdex.model.pretransaction;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class BroadcastExtraData {

    private Boolean enableMevProtection;

    private String jitoSignedTx;
}
