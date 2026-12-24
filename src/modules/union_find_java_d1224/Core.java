package com.igorkan.modules.union_find_java_d1224;

import java.util.*;

public final class Core implements Contract {
    private int[] p = new int[0], r = new int[0];
    private int comps = 0;
    @Override public void init(int n) {
        p = new int[n]; r = new int[n]; comps = n;
        for (int i = 0; i < n; ++i) p[i] = i;
    }
    private int find(int x) {
        while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; }
        return x;
    }
    @Override public boolean union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return false;
        if (r[ra] < r[rb]) p[ra] = rb;
        else if (r[ra] > r[rb]) p[rb] = ra;
        else { p[rb] = ra; r[ra]++; }
        comps--; return true;
    }
    @Override public boolean connected(int a, int b) { return find(a) == find(b); }
    @Override public int components() { return comps; }
}
