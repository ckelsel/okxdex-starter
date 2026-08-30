package io.github.ckelsel.okxdex.model.aggregator;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

@Data
public class TxHistory {

    private String chainId;

    private String txHash;

    private String height;

    private String txTime;

    private String status;

    private String txType;

    private String fromAddress;

    @JsonAlias({"dexRouter", "dexrouter"})
    private String dexRouter;

    private String toAddress;

    private TokenSideDetail fromTokenDetails;

    private TokenSideDetail toTokenDetails;

    @JsonAlias({"referralAmount", "referalAmount"})
    private String referralAmount;

    private String errorMsg;

    private String gasLimit;

    private String gasUsed;

    private String gasPrice;

    private String txFee;
}

@Data
class TokenSideDetail {

    private String symbol;

    private String amount;

    private String tokenAddress;
}
