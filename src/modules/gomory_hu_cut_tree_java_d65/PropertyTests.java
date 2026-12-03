package com.igorkan.modules.gomory_hu_cut_tree_java_d65;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        long seed = 918273645L;
        for (int trial = 0; trial < 45; trial++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int n = 2 + (int) ((seed >>> 3) % 6L);
            int count = n * 2;
            int[][] edges = new int[count][3];
            for (int i = 0; i < count; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int u = (int) ((seed >>> 5) % (long) n);
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int v = (int) ((seed >>> 5) % (long) n);
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                long cap = 1L + ((seed >>> 3) % 5L);
                edges[i][0] = u;
                edges[i][1] = v;
                edges[i][2] = (int) cap;
            }
            Core core = new Core();
            Types.CutTree tree = core.buildCutTree(n, edges);
            for (int s = 0; s < n; s++) {
                for (int t = s + 1; t < n; t++) {
                    long best = Long.MAX_VALUE;
                    for (int mask = 0; mask < (1 << n); mask++) {
                        if ((mask & (1 << s)) == 0 || (mask & (1 << t)) != 0) {
                            continue;
                        }
                        long cut = 0L;
                        for (int[] edge : edges) {
                            if (edge[0] == edge[1]) {
                                continue;
                            }
                            if (((mask >>> edge[0]) & 1) != ((mask >>> edge[1]) & 1)) {
                                cut += edge[2];
                            }
                        }
                        best = Math.min(best, cut);
                    }
                    java.util.HashSet<Integer> ancestors = new java.util.HashSet<>();
                    int cursor = s;
                    int steps = 0;
                    while (true) {
                        ancestors.add(cursor);
                        if (cursor == 0 || steps > n) {
                            break;
                        }
                        cursor = tree.parent()[cursor];
                        steps++;
                    }
                    long pathMin = Long.MAX_VALUE;
                    cursor = t;
                    steps = 0;
                    while (!ancestors.contains(cursor) && steps <= n) {
                        pathMin = Math.min(pathMin, tree.flow()[cursor]);
                        cursor = tree.parent()[cursor];
                        steps++;
                    }
                    int lca = cursor;
                    cursor = s;
                    steps = 0;
                    while (cursor != lca && steps <= n) {
                        pathMin = Math.min(pathMin, tree.flow()[cursor]);
                        cursor = tree.parent()[cursor];
                        steps++;
                    }
                    if (pathMin != best) {
                        throw new AssertionError("trial " + trial + " pair " + s + "," + t + " tree " + pathMin + " brute " + best);
                    }
                }
            }
        }
    }
}
