package com.igorkan.modules.tarjan_offline_lca_java_d65;

import java.util.*;

public final class Core implements Contract {
    private List<List<Integer>> adjacency;
    private List<List<Integer>> queryAt;
    private int[] queryU;
    private int[] queryV;
    private int[] dsu;
    private int[] ancestor;
    private boolean[] visited;
    private int[] component;
    private int activeComponent;
    private Types.LcaAnswer[] answers;

    @Override
    public Types.LcaAnswer[] offlineLca(int n, int[][] edges, Types.Query[] queries) {
        if (n <= 0) {
            return new Types.LcaAnswer[0];
        }
        adjacency = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adjacency.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length < 2) {
                continue;
            }
            int u = edge[0];
            int v = edge[1];
            if (u < 0 || u >= n || v < 0 || v >= n || u == v) {
                continue;
            }
            adjacency.get(u).add(v);
            adjacency.get(v).add(u);
        }
        int m = queries == null ? 0 : queries.length;
        queryAt = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            queryAt.add(new ArrayList<>());
        }
        queryU = new int[m];
        queryV = new int[m];
        answers = new Types.LcaAnswer[m];
        for (int i = 0; i < m; i++) {
            Types.Query query = queries[i];
            queryU[i] = query.u();
            queryV[i] = query.v();
            if (query.u() >= 0 && query.u() < n && query.v() >= 0 && query.v() < n) {
                queryAt.get(query.u()).add(i);
                if (query.v() != query.u()) {
                    queryAt.get(query.v()).add(i);
                }
            }
        }
        dsu = new int[n];
        ancestor = new int[n];
        visited = new boolean[n];
        component = new int[n];
        Arrays.fill(component, -1);
        for (int i = 0; i < n; i++) {
            dsu[i] = i;
        }
        int nextComponent = 0;
        for (int root = 0; root < n; root++) {
            if (!visited[root]) {
                activeComponent = nextComponent;
                dfs(root, -1);
                nextComponent++;
            }
        }
        return answers;
    }

    private int find(int x) {
        int root = x;
        while (dsu[root] != root) {
            root = dsu[root];
        }
        while (dsu[x] != root) {
            int next = dsu[x];
            dsu[x] = root;
            x = next;
        }
        return root;
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA != rootB) {
            dsu[rootB] = rootA;
        }
    }

    private void dfs(int u, int parent) {
        visited[u] = true;
        component[u] = activeComponent;
        dsu[u] = u;
        ancestor[u] = u;
        for (int v : adjacency.get(u)) {
            if (v == parent || visited[v]) {
                continue;
            }
            dfs(v, u);
            union(u, v);
            ancestor[find(u)] = u;
        }
        for (int index : queryAt.get(u)) {
            int other = queryU[index] == u ? queryV[index] : queryU[index];
            if (visited[other] && component[other] == activeComponent) {
                answers[index] = new Types.LcaAnswer(queryU[index], queryV[index], ancestor[find(other)]);
            }
        }
    }
}
