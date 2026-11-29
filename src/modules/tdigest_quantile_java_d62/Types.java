package com.igorkan.modules.tdigest_quantile_java_d62;

public final class Types {
    private Types() {}
    public record Centroid(double mean, double weight) {}

    public record DigestSummary(long count, double min, double max, int bins) {}
}
