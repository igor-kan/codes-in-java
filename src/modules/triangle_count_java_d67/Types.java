package com.igorkan.modules.triangle_count_java_d67;

public final class Types {
    private Types() {}
    public record GraphEdge(int u, int v) {}
    public record TriangleReport(long total, long[] perNode) {}
}
