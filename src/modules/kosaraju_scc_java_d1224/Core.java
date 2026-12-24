package com.igorkan.modules.kosaraju_scc_java_d1224;

import java.util.*;

public final class Core implements Contract {
    private void dfs1(int u, List<List<Integer>> g, boolean[] vis, List<Integer> ord) {
        vis[u] = true;
        for (int v : g.get(u)) if (!vis[v]) dfs1(v, g, vis, ord);
        ord.add(u);
    }
    private void dfs2(int u, List<List<Integer>> rg, boolean[] vis) {
        vis[u] = true;
        for (int v : rg.get(u)) if (!vis[v]) dfs2(v, rg, vis);
    }
    @Override public int sccCount(int n, int[] us, int[] vs) {
        List<List<Integer>> g = new ArrayList<>(), rg = new ArrayList<>();
        for (int i = 0; i < n; ++i) { g.add(new ArrayList<>()); rg.add(new ArrayList<>()); }
        for (int i = 0; i < us.length; ++i) { g.get(us[i]).add(vs[i]); rg.get(vs[i]).add(us[i]); }
        boolean[] vis = new boolean[n];
        List<Integer> ord = new ArrayList<>(n);
        for (int i = 0; i < n; ++i) if (!vis[i]) dfs1(i, g, vis, ord);
        Arrays.fill(vis, false);
        int cnt = 0;
        for (int i = n - 1; i >= 0; --i) {
            int u = ord.get(i);
            if (!vis[u]) { dfs2(u, rg, vis); cnt++; }
        }
        return cnt;
    }
}
