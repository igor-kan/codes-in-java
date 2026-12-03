package com.igorkan.modules.tarjan_offline_lca_java_d65;

public final class Types {
    private Types() {}
    public record Query(int u, int v) {}

    public record LcaAnswer(int u, int v, int lca) {}
}
