package com.igorkan.modules.dijkstra_java_d1224;

import java.util.*;

public final class Core implements Contract {
    @Override public long[] shortest(int n, int src, int[] us, int[] vs, long[] ws) {
        List<List<long[]>> g = new ArrayList<>();
        for (int i = 0; i < n; ++i) g.add(new ArrayList<>());
        for (int i = 0; i < us.length; ++i) g.get(us[i]).add(new long[]{vs[i], ws[i]});
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE / 4);
        dist[src] = 0L;
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.add(new long[]{0L, src});
        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            int u = (int) top[1];
            if (top[0] > dist[u]) continue;
            for (long[] e : g.get(u)) {
                long nd = top[0] + e[1];
                if (nd < dist[(int) e[0]]) { dist[(int) e[0]] = nd; pq.add(new long[]{nd, e[0]}); }
            }
        }
        return dist;
    }
}
