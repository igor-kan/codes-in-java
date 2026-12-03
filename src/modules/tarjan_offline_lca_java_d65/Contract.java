package com.igorkan.modules.tarjan_offline_lca_java_d65;

public interface Contract {
    Types.LcaAnswer[] offlineLca(int n, int[][] edges, Types.Query[] queries);
}
