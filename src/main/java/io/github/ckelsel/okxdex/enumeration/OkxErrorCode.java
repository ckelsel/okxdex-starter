package io.github.ckelsel.okxdex.enumeration;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum OkxErrorCode {
    SUCCESS(0, 200, "OK"),

    // Retryable
    RATE_LIMIT(50011, 429, "Too many requests"),
    SERVICE_TEMP(50001, 200, "Service temporarily unavailable"),
    SYSTEM_ERROR(50026, 500, "System error"),
    NODE_FAILED(81451, 200, "Node return failed"),
    COMMISSION_UNAVAILABLE(82001, 500, "Commission service unavailable"),
    CALLDATA_TOO_LARGE(80001, 200, "calldata too large, retry in 5m"),
    CALLDATA_TOO_LARGE_2(82116, 200, "calldata too large, retry in 5m"),
    SUI_QUERY_TIMEOUT(80004, 200, "SUI object query timeout"),

    // Auth
    MISSING_ACCESS_KEY(50103, 401, "OK_ACCESS_KEY required"),
    MISSING_PASSPHRASE(50104, 401, "OK_ACCESS_PASSPHRASE required"),
    WRONG_PASSPHRASE(50105, 401, "OK_ACCESS_PASSPHRASE invalid"),
    MISSING_SIGN(50106, 401, "OK_ACCESS_SIGN required"),
    MISSING_TS(50107, 401, "OK_ACCESS_TIMESTAMP required"),
    INVALID_KEY(50111, 401, "Invalid OK_ACCESS_KEY"),
    INVALID_TS(50112, 401, "Invalid timestamp"),
    INVALID_SIGN(50113, 401, "Invalid signature"),

    // Param
    REQUIRED_PARAM_EMPTY(50014, 400, "Required parameter is empty"),
    PARAM_ERROR(51000, 400, "Parameter error"),
    PARAM_INCORRECT(81001, 200, "Incorrect parameter"),

    // Unsupported / not exist
    CHAIN_NOT_SUPPORT(81104, 200, "Chain not support"),
    TOKEN_NOT_EXIST(81152, 200, "Coin not exist"),
    UNSUPPORTED_TOKEN(82104, 200, "Token unsupported"),
    UNSUPPORTED_CHAIN(82105, 200, "Chain unsupported"),

    // Limits / liquidity
    INSUFFICIENT_LIQUIDITY(82000, 200, "Insufficient liquidity"),
    MIN_AMOUNT(82102, 200, "Below minimum amount"),
    MAX_AMOUNT(82103, 200, "Exceeds maximum amount"),
    TOKEN_OBJ_LIMIT(80002, 200, "token object limit"),
    MAIN_TOKEN_OBJ_LIMIT(80003, 200, "mainnet token object limit"),
    SUI_OBJECT_INSUFFICIENT(80005, 200, "SUI object insufficient"),

    // Commission / info
    NO_APPROVAL_REQUIRED(82130, 200, "No authorization required"),
    WRONG_COMMISSION_ADDR(82003, 200, "Invalid commission address"),
    MEME_NO_COMMISSION(82004, 200, "Four.meme not support commission"),
    ASPECTA_NO_COMMISSION(82005, 200, "Aspecta not support commission"),

    // Risk
    PRICE_IMPACT_HIGH(82112, 200, "Price impact exceeds threshold"),

    // Idempotency
    DUPLICATE_SUBMIT(80000, 200, "Duplicate submit"),

    UNKNOWN(-1, 0, "Unknown error");

    private final int code;
    private final int http;
    private final String defaultMsg;

    public static OkxErrorCode from(int code) {
        for (var v : values()) {
            if (v.code == code) {
                return v;
            }
        }
        return UNKNOWN;
    }
}
