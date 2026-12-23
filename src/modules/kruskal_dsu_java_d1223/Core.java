package com.igorkan.modules.kruskal_dsu_java_d1223;

import java.util.*;

public final class Core implements Contract {
    private int find(int[] p, int x) { return p[x] == x ? x : (p[x] = find(p, p[x])); }
    @Override public long kruskalWeight(int n, int[] us, int[] vs, long[] ws) {
        Integer[] ord = new Integer[us.length];
        for (int i = 0; i < us.length; ++i) ord[i] = i;
        Arrays.sort(ord, Comparator.comparingLong(i -> ws[i]));
        int[] p = new int[n], r = new int[n];
        for (int i = 0; i < n; ++i) p[i] = i;
        long total = 0L;
        for (int idx : ord) {
            int ru = find(p, us[idx]), rv = find(p, vs[idx]);
            if (ru == rv) continue;
            if (r[ru] < r[rv]) p[ru] = rv;
            else if (r[ru] > r[rv]) p[rv] = ru;
            else { p[rv] = ru; r[ru]++; }
            total += ws[idx];
        }
        return total;
    }
}
