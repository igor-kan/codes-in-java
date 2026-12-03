package com.igorkan.modules.gomory_hu_cut_tree_java_d65;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
        int n = 12;
        int pairCount = n * (n - 1) / 2;
        int[][] edges = new int[pairCount][3];
        int index = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                edges[index][0] = i;
                edges[index][1] = j;
                edges[index][2] = 1 + (i + j) % 5;
                index++;
            }
        }
        Types.CutTree tree = core.buildCutTree(n, edges);
        long acc = 0L;
        for (long value : tree.flow()) {
            acc += value;
        }
        sink += acc;
        long ns = System.nanoTime() - t0;
        System.out.println("gomory_hu_cut_tree_java_d65 ns=" + ns + " sink=" + sink);
    }
}
