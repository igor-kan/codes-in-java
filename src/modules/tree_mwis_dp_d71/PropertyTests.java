package com.igorkan.modules.tree_mwis_dp_d71;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 710300L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = 1 + (int) ((seed >>> 1) % 10L);
        long[] weights = new long[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            weights[i] = ((seed >>> 1) % 26L) - 5L;
        }
        int[][] edges = new int[n - 1][2];
        for (int i = 1; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int parent = (int) ((seed >>> 1) % i);
            edges[i - 1][0] = i;
            edges[i - 1][1] = parent;
        }
        long want = 0L;
        for (int mask = 0; mask < (1 << n); mask++) {
            boolean ok = true;
            for (int[] e : edges) {
                if ((mask & (1 << e[0])) != 0 && (mask & (1 << e[1])) != 0) {
                    ok = false;
                    break;
                }
            }
            if (!ok) {
                continue;
            }
            long total = 0L;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    total += weights[i];
                }
            }
            if (total > want) {
                want = total;
            }
        }
        Types.MwisResult got = core.maxWeightIndependentSet(weights, edges);
        if (got.weight() != want) {
            throw new AssertionError("trial " + trial + " weight " + got.weight() + " want " + want);
        }
        if (got.chosen().length != n) {
            throw new AssertionError("trial " + trial + " chosen length");
        }
        for (int[] e : edges) {
            if (got.chosen()[e[0]] && got.chosen()[e[1]]) {
                throw new AssertionError("trial " + trial + " adjacent vertices selected");
            }
        }
        long sum = 0L;
        for (int i = 0; i < n; i++) {
            if (got.chosen()[i]) {
                sum += weights[i];
            }
        }
        if (sum != got.weight() || got.weight() < 0L) {
            throw new AssertionError("trial " + trial + " accounting mismatch");
        }
    }
    }
}
