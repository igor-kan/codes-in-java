package com.igorkan.modules.tree_mwis_dp_d71;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int n = 64;
    long[] weights = new long[n];
    int[][] edges = new int[n - 1][2];
    for (int i = 0; i < n; i++) {
        weights[i] = (i * 17) % 23 - 5;
        if (i > 0) {
            edges[i - 1][0] = i;
            edges[i - 1][1] = i - 1;
        }
    }
    for (int rep = 0; rep < 2000; rep++) {
        sink += core.maxWeightIndependentSet(weights, edges).weight();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("tree_mwis_dp_d71 ns=" + ns + " sink=" + sink);
    }
}
