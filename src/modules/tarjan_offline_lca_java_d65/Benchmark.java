package com.igorkan.modules.tarjan_offline_lca_java_d65;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
        int n = 512;
        int[][] edges = new int[n - 1][2];
        for (int i = 1; i < n; i++) {
            edges[i - 1][0] = i - 1;
            edges[i - 1][1] = i;
        }
        Types.Query[] queries = new Types.Query[256];
        for (int i = 0; i < queries.length; i++) {
            queries[i] = new Types.Query(i % n, (i * 37) % n);
        }
        Types.LcaAnswer[] answers = core.offlineLca(n, edges, queries);
        long acc = 0L;
        for (Types.LcaAnswer answer : answers) {
            if (answer != null) {
                acc += answer.lca();
            }
        }
        sink += acc;
        long ns = System.nanoTime() - t0;
        System.out.println("tarjan_offline_lca_java_d65 ns=" + ns + " sink=" + sink);
    }
}
