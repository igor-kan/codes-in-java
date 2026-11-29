package com.igorkan.modules.range_coder_arith_java_d62;

public final class Types {
    private Types() {}
    public record CoderStats(int inputBytes, int outputBytes) {}

    public static final int CODER_EOF = 256;
    public static final int CODER_ALPHABET = 257;
}
