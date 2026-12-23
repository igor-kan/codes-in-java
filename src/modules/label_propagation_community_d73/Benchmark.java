package com.igorkan.modules.label_propagation_community_d73;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
int nodes = 48;
int[][] edges = new int[nodes][2];
for (int i = 0; i < nodes; i++) {
    edges[i][0] = i;
    edges[i][1] = (i + 1) % nodes;
}
for (int rep = 0; rep < 600; rep++) {
    sink += core.detect(nodes, edges, 100).distinctLabels();
}
        long ns = System.nanoTime() - t0;
        System.out.println("label_propagation_community_d73 ns=" + ns + " sink=" + sink);
    }
}
