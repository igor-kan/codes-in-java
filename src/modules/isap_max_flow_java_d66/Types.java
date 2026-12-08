package com.igorkan.modules.isap_max_flow_java_d66;

public final class Types {
    private Types() {}
    public record FlowEdge(int from, int to, long cap) {}
    public record FlowReport(long maxFlow) {}
}
