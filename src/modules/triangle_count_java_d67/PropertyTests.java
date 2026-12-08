package com.igorkan.modules.triangle_count_java_d67;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 20251234L;
    for (int trial = 0; trial < 80; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = 1 + (int) ((seed >>> 1) % 9L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int edgeCount = (int) ((seed >>> 1) % (n * 3L + 1L));
        ArrayList<Types.GraphEdge> list = new ArrayList<>();
        for (int k = 0; k < edgeCount; k++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int u = (int) ((seed >>> 1) % n);
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int v = (int) ((seed >>> 1) % n);
            list.add(new Types.GraphEdge(u, v));
            if (k % 5 == 0) {
                list.add(new Types.GraphEdge(v, u));
            }
        }
        Types.GraphEdge[] edges = list.toArray(new Types.GraphEdge[0]);
        boolean[][] adj = new boolean[n][n];
        for (Types.GraphEdge e : edges) {
            if (e.u() < 0 || e.u() >= n || e.v() < 0 || e.v() >= n || e.u() == e.v()) {
                continue;
            }
            adj[e.u()][e.v()] = true;
            adj[e.v()][e.u()] = true;
        }
        long[] wantPer = new long[n];
        long wantTotal = 0L;
        for (int a = 0; a < n; a++) {
            for (int b = a + 1; b < n; b++) {
                if (!adj[a][b]) {
                    continue;
                }
                for (int c = b + 1; c < n; c++) {
                    if (adj[a][c] && adj[b][c]) {
                        wantTotal++;
                        wantPer[a]++;
                        wantPer[b]++;
                        wantPer[c]++;
                    }
                }
            }
        }
        Types.TriangleReport report = core.countTriangles(n, edges);
        if (report.total() != wantTotal) {
            throw new AssertionError("trial " + trial + " total " + report.total() + " want " + wantTotal);
        }
        long incidence = 0L;
        for (int i = 0; i < n; i++) {
            if (report.perNode()[i] != wantPer[i]) {
                throw new AssertionError("trial " + trial + " node " + i);
            }
            incidence += report.perNode()[i];
        }
        if (incidence != report.total() * 3L) {
            throw new AssertionError("trial " + trial + " incidence");
        }
    }
    }
}
