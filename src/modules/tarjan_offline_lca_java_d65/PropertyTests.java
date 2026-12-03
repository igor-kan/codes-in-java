package com.igorkan.modules.tarjan_offline_lca_java_d65;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        long seed = 555000111L;
        for (int trial = 0; trial < 40; trial++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int n = 1 + (int) ((seed >>> 3) % 10L);
            int[] parent = new int[n];
            parent[0] = -1;
            int[][] edges = new int[Math.max(0, n - 1)][2];
            for (int v = 1; v < n; v++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                parent[v] = (int) ((seed >>> 5) % (long) v);
                edges[v - 1][0] = parent[v];
                edges[v - 1][1] = v;
            }
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int m = 1 + (int) ((seed >>> 7) % 12L);
            Types.Query[] queries = new Types.Query[m];
            for (int i = 0; i < m; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int u = (int) ((seed >>> 9) % (long) n);
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int v = (int) ((seed >>> 9) % (long) n);
                queries[i] = new Types.Query(u, v);
            }
            Core core = new Core();
            Types.LcaAnswer[] answers = core.offlineLca(n, edges, queries);
            for (int i = 0; i < m; i++) {
                int u = queries[i].u();
                int v = queries[i].v();
                java.util.HashSet<Integer> ancestors = new java.util.HashSet<>();
                int cursor = u;
                while (cursor != -1) {
                    ancestors.add(cursor);
                    cursor = parent[cursor];
                }
                int expected = v;
                while (!ancestors.contains(expected)) {
                    expected = parent[expected];
                }
                if (answers[i] == null || answers[i].lca() != expected) {
                    throw new AssertionError("trial " + trial + " query " + i);
                }
            }
        }
    }
}
