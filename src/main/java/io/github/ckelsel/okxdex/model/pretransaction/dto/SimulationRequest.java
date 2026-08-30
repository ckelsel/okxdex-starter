package io.github.ckelsel.okxdex.model.pretransaction.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
public class SimulationRequest {
    private String fromAddress;
    private String toAddress;
    private String chainIndex;
    private String txAmount;
    private ExtJson extJson;
    private String priorityFee;
    private String gasPrice;
    private Boolean includeDebug;

    @Data
    @RequiredArgsConstructor
    public static class ExtJson {
        private String inputData;
    }
}
