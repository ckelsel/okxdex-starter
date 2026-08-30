package io.github.ckelsel.okxdex.model.pretransaction;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TxSupportedChain {

    private String name;

    private String logoUrl;

    private String shortName;

    private String chainIndex;
}
