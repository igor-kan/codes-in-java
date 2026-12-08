package com.igorkan.modules.isap_max_flow_java_d66;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 99173L;
    for (int trial = 0; trial < 50; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = 2 + (int) ((seed >>> 1) % 5L);
        java.util.ArrayList<Types.FlowEdge> list = new java.util.ArrayList<>();
        for (int e = 0; e < n * 2; e++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int from = (int) ((seed >>> 1) % n);
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int to = (int) ((seed >>> 1) % n);
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            long cap = Math.floorMod(seed, 10L);
            if (from != to) {
                list.add(new Types.FlowEdge(from, to, cap));
            }
        }
        Types.FlowEdge[] edges = list.toArray(new Types.FlowEdge[0]);
        long got = core.maxFlow(n, 0, n - 1, edges).maxFlow();
        long best = Long.MAX_VALUE;
        for (int mask = 0; mask < (1 << n); mask++) {
            if ((mask & 1) == 0 || (mask & (1 << (n - 1))) != 0) {
                continue;
            }
            long cut = 0L;
            for (Types.FlowEdge edge : edges) {
                if (edge.cap() <= 0L) {
                    continue;
                }
                if ((mask & (1 << edge.from())) != 0 && (mask & (1 << edge.to())) == 0) {
                    cut += edge.cap();
                }
            }
            if (cut < best) {
                best = cut;
            }
        }
        if (got != best) {
            throw new AssertionError("trial " + trial + " flow " + got + " want " + best);
        }
    }
    }
}
