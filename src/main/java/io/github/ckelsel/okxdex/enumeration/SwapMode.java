package io.github.ckelsel.okxdex.enumeration;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum SwapMode {
    EXACT_IN("exactIn"),
    EXACT_OUT("exactOut");

    private final String value;
}
