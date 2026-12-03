package com.igorkan.modules.gomory_hu_cut_tree_java_d65;

import java.util.*;

public final class Core implements Contract {
    private static final class FlowArc {
        final int to;
        final int rev;
        long cap;

        FlowArc(int to, int rev, long cap) {
            this.to = to;
            this.rev = rev;
            this.cap = cap;
        }
    }

    private static void addArc(List<List<FlowArc>> graph, int u, int v, long cap) {
        FlowArc forward = new FlowArc(v, graph.get(v).size(), cap);
        FlowArc backward = new FlowArc(u, graph.get(u).size(), 0L);
        graph.get(u).add(forward);
        graph.get(v).add(backward);
    }

    private static boolean bfs(List<List<FlowArc>> graph, int[] level, int s, int t) {
        Arrays.fill(level, -1);
        level[s] = 0;
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(s);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (FlowArc arc : graph.get(u)) {
                if (arc.cap > 0L && level[arc.to] < 0) {
                    level[arc.to] = level[u] + 1;
                    queue.add(arc.to);
                }
            }
        }
        return level[t] >= 0;
    }

    private static long dfs(List<List<FlowArc>> graph, int[] level, int[] iter, int u, int t, long limit) {
        if (u == t) {
            return limit;
        }
        for (; iter[u] < graph.get(u).size(); iter[u]++) {
            FlowArc arc = graph.get(u).get(iter[u]);
            if (arc.cap > 0L && level[arc.to] == level[u] + 1) {
                long pushed = dfs(graph, level, iter, arc.to, t, Math.min(limit, arc.cap));
                if (pushed > 0L) {
                    arc.cap -= pushed;
                    graph.get(arc.to).get(arc.rev).cap += pushed;
                    return pushed;
                }
            }
        }
        return 0L;
    }

    private static long maxFlow(int n, int[][] edges, int s, int t, boolean[] reachable) {
        List<List<FlowArc>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length < 3) {
                continue;
            }
            int u = edge[0];
            int v = edge[1];
            long cap = edge[2];
            if (u < 0 || u >= n || v < 0 || v >= n || u == v || cap <= 0L) {
                continue;
            }
            addArc(graph, u, v, cap);
            addArc(graph, v, u, cap);
        }
        int[] level = new int[n];
        int[] iter = new int[n];
        long flow = 0L;
        while (bfs(graph, level, s, t)) {
            Arrays.fill(iter, 0);
            long pushed;
            while ((pushed = dfs(graph, level, iter, s, t, Long.MAX_VALUE)) > 0L) {
                flow += pushed;
            }
        }
        Arrays.fill(reachable, false);
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        reachable[s] = true;
        queue.add(s);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (FlowArc arc : graph.get(u)) {
                if (arc.cap > 0L && !reachable[arc.to]) {
                    reachable[arc.to] = true;
                    queue.add(arc.to);
                }
            }
        }
        return flow;
    }

    @Override
    public Types.CutTree buildCutTree(int n, int[][] edges) {
        if (n <= 0) {
            return new Types.CutTree(new int[0], new long[0]);
        }
        int[] parent = new int[n];
        long[] flow = new long[n];
        for (int s = 1; s < n; s++) {
            int t = parent[s];
            boolean[] reachable = new boolean[n];
            long value = maxFlow(n, edges, s, t, reachable);
            for (int i = 0; i < n; i++) {
                if (i != s && reachable[i] && parent[i] == t) {
                    parent[i] = s;
                }
            }
            int parentOfT = parent[t];
            if (reachable[parentOfT]) {
                parent[s] = parentOfT;
                parent[t] = s;
                flow[s] = flow[t];
                flow[t] = value;
            } else {
                flow[s] = value;
            }
        }
        return new Types.CutTree(parent, flow);
    }
}
