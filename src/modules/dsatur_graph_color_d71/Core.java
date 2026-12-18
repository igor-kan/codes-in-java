package com.igorkan.modules.dsatur_graph_color_d71;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.ColorResult dsaturColor(int n, int[][] edges) {
        if (n <= 0) {
            return new Types.ColorResult(new int[0], 0);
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
        int[] colors = new int[n];
        Arrays.fill(colors, -1);
        int[] mark = new int[n + 1];
        int stamp = 0;
        for (int step = 0; step < n; step++) {
            int best = -1;
            int bestSat = -1;
            int bestDeg = -1;
            for (int v = 0; v < n; v++) {
                if (colors[v] != -1) {
                    continue;
                }
                stamp++;
                int sat = 0;
                for (int nb : adj.get(v)) {
                    int c = colors[nb];
                    if (c >= 0 && mark[c] != stamp) {
                        mark[c] = stamp;
                        sat++;
                    }
                }
                int deg = adj.get(v).size();
                if (sat > bestSat || (sat == bestSat && deg > bestDeg)) {
                    best = v;
                    bestSat = sat;
                    bestDeg = deg;
                }
            }
            stamp++;
            for (int nb : adj.get(best)) {
                int c = colors[nb];
                if (c >= 0) {
                    mark[c] = stamp;
                }
            }
            int color = 0;
            while (color <= n && mark[color] == stamp) {
                color++;
            }
            colors[best] = color;
        }
        int maxColor = -1;
        for (int c : colors) {
            if (c > maxColor) {
                maxColor = c;
            }
        }
        return new Types.ColorResult(colors, maxColor + 1);
    }
}
