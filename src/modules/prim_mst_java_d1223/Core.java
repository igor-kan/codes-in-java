package com.igorkan.modules.prim_mst_java_d1223;

import java.util.*;

public final class Core implements Contract {
    @Override public long mstWeight(int n, int[] us, int[] vs, long[] ws) {
        List<List<long[]>> g = new ArrayList<>(n);
        for (int i = 0; i < n; ++i) g.add(new ArrayList<>());
        for (int i = 0; i < us.length; ++i) {
            g.get(us[i]).add(new long[]{vs[i], ws[i]});
            g.get(vs[i]).add(new long[]{us[i], ws[i]});
        }
        boolean[] vis = new boolean[n];
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.add(new long[]{0L, 0L});
        long total = 0L;
        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            int u = (int) top[1];
            if (vis[u]) continue;
            vis[u] = true; total += top[0];
            for (long[] e : g.get(u)) if (!vis[(int) e[0]]) pq.add(new long[]{e[1], e[0]});
        }
        return total;
    }
}
