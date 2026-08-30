package io.github.ckelsel.okxdex.model.aggregator;

import lombok.Data;
import java.util.List;

@Data
public class SwapInstruction {

    private List<String> addressLookupTableAccount;

    private List<SolInstruction> instructionLists;

    private RouterResult routerResult;

    private SwapTxSol tx;
}
