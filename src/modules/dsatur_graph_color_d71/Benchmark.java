package com.igorkan.modules.dsatur_graph_color_d71;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int n = 40;
    List<int[]> edgeList = new ArrayList<>();
    for (int i = 0; i < n; i++) {
        for (int j = i + 1; j < n; j++) {
            if ((i * 31 + j * 17) % 5 == 0) {
                edgeList.add(new int[]{i, j});
            }
        }
    }
    int[][] edges = edgeList.toArray(new int[0][]);
    for (int rep = 0; rep < 500; rep++) {
        sink += core.dsaturColor(n, edges).colorCount();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("dsatur_graph_color_d71 ns=" + ns + " sink=" + sink);
    }
}
