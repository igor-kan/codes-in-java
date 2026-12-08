package com.igorkan.modules.isap_max_flow_java_d66;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int nodes = 40;
    java.util.ArrayList<Types.FlowEdge> list = new java.util.ArrayList<>();
    for (int i = 1; i < nodes - 1; i++) {
        list.add(new Types.FlowEdge(0, i, 5L));
        list.add(new Types.FlowEdge(i, nodes - 1, 5L));
    }
    Types.FlowEdge[] edges = list.toArray(new Types.FlowEdge[0]);
    for (int rep = 0; rep < 100; rep++) {
        sink += core.maxFlow(nodes, 0, nodes - 1, edges).maxFlow();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("isap_max_flow_java_d66 ns=" + ns + " sink=" + sink);
    }
}
