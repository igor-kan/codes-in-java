package com.igorkan.modules.optimal_word_wrap_java_d66;

public final class Types {
    private Types() {}
    public record WrapResult(long cost, int[] breaks) {}
}
