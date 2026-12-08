package com.igorkan.modules.triangle_count_java_d67;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.TriangleReport countTriangles(int nodes, Types.GraphEdge[] edges) {
        if (nodes <= 0) {
            return new Types.TriangleReport(0L, new long[0]);
        }
        int[] degree = new int[nodes];
        Set<Long> seen = new HashSet<>();
        for (Types.GraphEdge e : edges) {
            if (e.u() < 0 || e.u() >= nodes || e.v() < 0 || e.v() >= nodes || e.u() == e.v()) {
                continue;
            }
            int a = Math.min(e.u(), e.v());
            int b = Math.max(e.u(), e.v());
            long key = ((long) a << 32) ^ (b & 0xFFFFFFFFL);
            if (seen.add(key)) {
                degree[a]++;
                degree[b]++;
            }
        }
        List<Set<Integer>> forward = new ArrayList<>(nodes);
        for (int i = 0; i < nodes; i++) {
            forward.add(new HashSet<>());
        }
        for (long key : seen) {
            int a = (int) (key >>> 32);
            int b = (int) (key & 0xFFFFFFFFL);
            if (degree[a] < degree[b] || (degree[a] == degree[b] && a < b)) {
                forward.get(a).add(b);
            } else {
                forward.get(b).add(a);
            }
        }
        long[] per = new long[nodes];
        long total = 0L;
        for (int u = 0; u < nodes; u++) {
            for (int v : forward.get(u)) {
                for (int w : forward.get(v)) {
                    if (forward.get(u).contains(w)) {
                        total++;
                        per[u]++;
                        per[v]++;
                        per[w]++;
                    }
                }
            }
        }
        return new Types.TriangleReport(total, per);
    }
}
