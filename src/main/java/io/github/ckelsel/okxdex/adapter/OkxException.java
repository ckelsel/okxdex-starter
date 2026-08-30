package io.github.ckelsel.okxdex.adapter;

import lombok.Getter;

@Getter
public class OkxException extends RuntimeException {
    private final int httpStatus;
    private final int code;

    public OkxException(int httpStatus, int code, String message) {
        super(message == null || message.isBlank() ? ("OKX error " + code) : message);
        this.httpStatus = httpStatus;
        this.code = code;
    }
}
