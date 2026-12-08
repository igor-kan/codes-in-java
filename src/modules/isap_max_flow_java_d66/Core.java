package com.igorkan.modules.isap_max_flow_java_d66;

import java.util.*;

public final class Core implements Contract {
    private static final class Edge {
        final int to;
        final int rev;
        long cap;

        Edge(int to, int rev, long cap) {
            this.to = to;
            this.rev = rev;
            this.cap = cap;
        }
    }

    @Override
    public Types.FlowReport maxFlow(int nodes, int source, int sink, Types.FlowEdge[] edges) {
        if (nodes <= 0 || source < 0 || sink < 0 || source >= nodes || sink >= nodes || source == sink) {
            return new Types.FlowReport(0L);
        }
        java.util.List<java.util.List<Edge>> adj = new java.util.ArrayList<>(nodes);
        for (int i = 0; i < nodes; i++) {
            adj.add(new java.util.ArrayList<>());
        }
        for (Types.FlowEdge e : edges) {
            if (e.from() < 0 || e.from() >= nodes || e.to() < 0 || e.to() >= nodes
                    || e.from() == e.to() || e.cap() <= 0L) {
                continue;
            }
            int from = e.from();
            int to = e.to();
            int revTarget = adj.get(to).size();
            adj.get(from).add(new Edge(to, revTarget, e.cap()));
            int revIndex = adj.get(from).size() - 1;
            adj.get(to).add(new Edge(from, revIndex, 0L));
        }
        int[] level = new int[nodes];
        java.util.Arrays.fill(level, nodes);
        level[sink] = 0;
        int[] queue = new int[nodes];
        int head = 0;
        int tail = 0;
        queue[tail++] = sink;
        while (head < tail) {
            int v = queue[head++];
            java.util.List<Edge> out = adj.get(v);
            for (int idx = 0; idx < out.size(); idx++) {
                Edge e = out.get(idx);
                int u = e.to;
                if (adj.get(u).get(e.rev).cap > 0L && level[u] == nodes) {
                    level[u] = level[v] + 1;
                    queue[tail++] = u;
                }
            }
        }
        if (level[source] >= nodes) {
            return new Types.FlowReport(0L);
        }
        int[] gap = new int[nodes + 2];
        for (int v = 0; v < nodes; v++) {
            if (level[v] < nodes) {
                gap[level[v]]++;
            }
        }
        int[] cur = new int[nodes];
        int[] pre = new int[nodes];
        int[] preEdge = new int[nodes];
        java.util.Arrays.fill(pre, -1);
        long flow = 0L;
        int u = source;
        while (level[source] < nodes) {
            if (u == sink) {
                long aug = Long.MAX_VALUE;
                int v = sink;
                while (v != source) {
                    int p = pre[v];
                    if (p < 0) {
                        break;
                    }
                    long cap = adj.get(p).get(preEdge[v]).cap;
                    if (cap < aug) {
                        aug = cap;
                    }
                    v = p;
                }
                if (aug <= 0L) {
                    break;
                }
                v = sink;
                while (v != source) {
                    int p = pre[v];
                    if (p < 0) {
                        break;
                    }
                    int idx = preEdge[v];
                    Edge edge = adj.get(p).get(idx);
                    edge.cap -= aug;
                    adj.get(v).get(edge.rev).cap += aug;
                    v = p;
                }
                flow += aug;
                u = source;
                continue;
            }
            boolean advanced = false;
            java.util.List<Edge> out = adj.get(u);
            while (cur[u] < out.size()) {
                int i = cur[u];
                Edge e = out.get(i);
                if (e.cap > 0L && level[u] == level[e.to] + 1) {
                    pre[e.to] = u;
                    preEdge[e.to] = i;
                    u = e.to;
                    advanced = true;
                    break;
                }
                cur[u]++;
            }
            if (advanced) {
                continue;
            }
            gap[level[u]]--;
            if (gap[level[u]] == 0) {
                break;
            }
            int minLevel = nodes;
            for (int i = 0; i < out.size(); i++) {
                Edge e = out.get(i);
                if (e.cap > 0L && level[e.to] < minLevel) {
                    minLevel = level[e.to];
                }
            }
            level[u] = minLevel + 1;
            gap[level[u]]++;
            cur[u] = 0;
            if (u != source) {
                u = pre[u];
                if (u < 0) {
                    u = source;
                }
            }
        }
        return new Types.FlowReport(flow);
    }
}
