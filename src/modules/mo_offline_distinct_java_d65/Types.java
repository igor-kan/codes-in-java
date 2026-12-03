package com.igorkan.modules.mo_offline_distinct_java_d65;

public final class Types {
    private Types() {}
    public record RangeQuery(int left, int right) {}

    public record QueryResult(int left, int right, int distinct) {}
}
