package com.igorkan.modules.robdd_reduce_java_d62;

public final class Types {
    private Types() {}
    public static final int BDD_FALSE = 0;
    public static final int BDD_TRUE = 1;

    public record BddStats(int nodes, int vars) {}
}
