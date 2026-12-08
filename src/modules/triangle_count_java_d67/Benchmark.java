package com.igorkan.modules.triangle_count_java_d67;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int nodes = 40;
    ArrayList<Types.GraphEdge> list = new ArrayList<>();
    for (int i = 0; i < nodes; i++) {
        for (int j = i + 1; j < nodes; j++) {
            list.add(new Types.GraphEdge(i, j));
        }
    }
    Types.GraphEdge[] edges = list.toArray(new Types.GraphEdge[0]);
    for (int rep = 0; rep < 50; rep++) {
        sink += core.countTriangles(nodes, edges).total();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("triangle_count_java_d67 ns=" + ns + " sink=" + sink);
    }
}
