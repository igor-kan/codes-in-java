package com.igorkan.modules.gomory_hu_cut_tree_java_d65;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        int n = 3;
        int[][] edges = {{0, 1, 2}, {1, 2, 3}, {0, 2, 1}};
        Types.CutTree tree = core.buildCutTree(n, edges);
        if (tree.parent().length != n || tree.flow().length != n) {
            throw new AssertionError("cut tree shape mismatch");
        }
        for (int s = 0; s < n; s++) {
            for (int t = s + 1; t < n; t++) {
                long best = Long.MAX_VALUE;
                for (int mask = 0; mask < (1 << n); mask++) {
                    if ((mask & (1 << s)) == 0 || (mask & (1 << t)) != 0) {
                        continue;
                    }
                    long cut = 0L;
                    for (int[] edge : edges) {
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
                    throw new AssertionError("pair " + s + "," + t + " tree " + pathMin + " brute " + best);
                }
            }
        }
        Types.CutTree single = core.buildCutTree(1, new int[0][0]);
        if (single.parent().length != 1 || single.flow().length != 1) {
            throw new AssertionError("single vertex tree mismatch");
        }
        Invariants.ensure(true, "unit ok");
    }
}
