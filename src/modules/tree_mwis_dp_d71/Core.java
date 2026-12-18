package com.igorkan.modules.tree_mwis_dp_d71;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.MwisResult maxWeightIndependentSet(long[] weights, int[][] edges) {
        int n = weights.length;
        if (n == 0) {
            return new Types.MwisResult(0L, new boolean[0]);
        }
        List<List<Integer>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            if (u < 0 || v < 0 || u >= n || v >= n || u == v) {
                continue;
            }
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int[] parent = new int[n];
        Arrays.fill(parent, -2);
        int[] order = new int[n];
        int orderSize = 0;
        int[] roots = new int[n];
        int rootCount = 0;
        for (int start = 0; start < n; start++) {
            if (parent[start] != -2) {
                continue;
            }
            parent[start] = -1;
            roots[rootCount++] = start;
            int[] stack = new int[n];
            int top = 0;
            stack[top++] = start;
            while (top > 0) {
                int u = stack[--top];
                order[orderSize++] = u;
                for (int v : adj.get(u)) {
                    if (parent[v] == -2) {
                        parent[v] = u;
                        stack[top++] = v;
                    }
                }
            }
        }
        long[] dpExclude = new long[n];
        long[] dpInclude = new long[n];
        for (int pos = orderSize - 1; pos >= 0; pos--) {
            int u = order[pos];
            long include = weights[u];
            long exclude = 0L;
            for (int v : adj.get(u)) {
                if (parent[v] == u) {
                    include += dpExclude[v];
                    exclude += Math.max(dpExclude[v], dpInclude[v]);
                }
            }
            dpInclude[u] = include;
            dpExclude[u] = exclude;
        }
        boolean[] chosen = new boolean[n];
        for (int r = 0; r < rootCount; r++) {
            int root = roots[r];
            chosen[root] = dpInclude[root] > dpExclude[root];
        }
        for (int pos = 0; pos < orderSize; pos++) {
            int u = order[pos];
            int p = parent[u];
            if (p == -1) {
                continue;
            }
            if (chosen[p]) {
                chosen[u] = false;
            } else {
                chosen[u] = dpInclude[u] > dpExclude[u];
            }
        }
        long total = 0L;
        for (int i = 0; i < n; i++) {
            if (chosen[i]) {
                total += weights[i];
            }
        }
        return new Types.MwisResult(total, chosen);
    }
}
