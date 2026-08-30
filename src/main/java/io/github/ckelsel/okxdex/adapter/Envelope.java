package io.github.ckelsel.okxdex.adapter;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class Envelope<T> {

    private String code;
    private String msg;
    private T data;

    public int codeInt() {
        return Integer.valueOf(code);
    }
}
