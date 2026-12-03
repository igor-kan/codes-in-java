package com.igorkan.modules.mo_offline_distinct_java_d65;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        int[] values = {1, 2, 1, 3, 2, 1};
        Types.RangeQuery[] queries = {
            new Types.RangeQuery(0, 2),
            new Types.RangeQuery(1, 4),
            new Types.RangeQuery(0, 5),
            new Types.RangeQuery(3, 3),
        };
        Types.QueryResult[] answers = core.distinctCounts(values, queries);
        if (answers[0].distinct() != 2 || answers[1].distinct() != 3
                || answers[2].distinct() != 3 || answers[3].distinct() != 1) {
            throw new AssertionError("deterministic distinct mismatch");
        }
        if (core.distinctCounts(values, new Types.RangeQuery[0]).length != 0) {
            throw new AssertionError("empty queries must return empty output");
        }
        Types.QueryResult[] single = core.distinctCounts(new int[] {9}, new Types.RangeQuery[] {new Types.RangeQuery(0, 0)});
        if (single[0].distinct() != 1) {
            throw new AssertionError("single element distinct mismatch");
        }
        Invariants.ensure(true, "unit ok");
    }
}
