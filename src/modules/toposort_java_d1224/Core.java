package com.igorkan.modules.toposort_java_d1224;

import java.util.*;

public final class Core implements Contract {
    @Override public int[] topoOrder(int n, int[] us, int[] vs) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; ++i) g.add(new ArrayList<>());
        int[] indeg = new int[n];
        for (int i = 0; i < us.length; ++i) { g.get(us[i]).add(vs[i]); indeg[vs[i]]++; }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < n; ++i) if (indeg[i] == 0) pq.add(i);
        int[] out = new int[n]; int idx = 0;
        while (!pq.isEmpty()) {
            int u = pq.poll(); out[idx++] = u;
            for (int v : g.get(u)) if (--indeg[v] == 0) pq.add(v);
        }
        return idx == n ? out : new int[0];
    }
}
