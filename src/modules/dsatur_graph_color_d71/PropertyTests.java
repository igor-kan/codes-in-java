package com.igorkan.modules.dsatur_graph_color_d71;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 710400L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 13L);
        List<int[]> edgeList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                if (((seed >>> 1) % 100L) < 35L) {
                    edgeList.add(new int[]{i, j});
                }
            }
        }
        int[][] edges = edgeList.toArray(new int[0][]);
        Types.ColorResult got = core.dsaturColor(n, edges);
        if (got.colors().length != n) {
            throw new AssertionError("trial " + trial + " colors length");
        }
        if (n == 0) {
            if (got.colorCount() != 0) {
                throw new AssertionError("trial " + trial + " empty count");
            }
            continue;
        }
        if (got.colorCount() < 1 || got.colorCount() > n) {
            throw new AssertionError("trial " + trial + " color count " + got.colorCount());
        }
        boolean[] used = new boolean[got.colorCount()];
        for (int c : got.colors()) {
            if (c < 0 || c >= got.colorCount()) {
                throw new AssertionError("trial " + trial + " color out of range");
            }
            used[c] = true;
        }
        for (boolean flag : used) {
            if (!flag) {
                throw new AssertionError("trial " + trial + " unused color");
            }
        }
        for (int[] e : edges) {
            if (got.colors()[e[0]] == got.colors()[e[1]]) {
                throw new AssertionError("trial " + trial + " invalid edge coloring");
            }
        }
        int[] degrees = new int[n];
        for (int[] e : edges) {
            degrees[e[0]]++;
            degrees[e[1]]++;
        }
        int maxDegree = 0;
        for (int d : degrees) {
            if (d > maxDegree) {
                maxDegree = d;
            }
        }
        if (got.colorCount() > maxDegree + 1) {
            throw new AssertionError("trial " + trial + " exceeds degree bound");
        }
        if (edges.length == 0 && got.colorCount() != 1) {
            throw new AssertionError("trial " + trial + " edgeless count");
        }
        Types.ColorResult again = core.dsaturColor(n, edges);
        if (again.colorCount() != got.colorCount() || !Arrays.equals(again.colors(), got.colors())) {
            throw new AssertionError("trial " + trial + " nondeterministic");
        }
    }
    }
}
