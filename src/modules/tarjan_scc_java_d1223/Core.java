package com.igorkan.modules.tarjan_scc_java_d1223;

import java.util.*;

public final class Core implements Contract {
    private int timer = 0, cid = 0;
    private int[] tin, low, comp;
    private boolean[] onSt;
    private ArrayDeque<Integer> st;
    private List<List<Integer>> g;
    private void dfs(int u) {
        tin[u] = low[u] = timer++;
        st.push(u); onSt[u] = true;
        for (int v : g.get(u)) {
            if (tin[v] == -1) { dfs(v); low[u] = Math.min(low[u], low[v]); }
            else if (onSt[v]) low[u] = Math.min(low[u], tin[v]);
        }
        if (low[u] == tin[u]) {
            while (true) {
                int x = st.pop(); onSt[x] = false; comp[x] = cid;
                if (x == u) break;
            }
            cid++;
        }
    }
    @Override public int countComponents(int n, int[] us, int[] vs) {
        g = new ArrayList<>(n);
        for (int i = 0; i < n; ++i) g.add(new ArrayList<>());
        for (int i = 0; i < us.length; ++i) g.get(us[i]).add(vs[i]);
        tin = new int[n]; Arrays.fill(tin, -1);
        low = new int[n]; comp = new int[n]; onSt = new boolean[n]; st = new ArrayDeque<>();
        timer = 0; cid = 0;
        for (int i = 0; i < n; ++i) if (tin[i] == -1) dfs(i);
        return cid;
    }
}
