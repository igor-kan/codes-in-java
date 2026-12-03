package com.igorkan.modules.mo_offline_distinct_java_d65;

public interface Contract {
    Types.QueryResult[] distinctCounts(int[] values, Types.RangeQuery[] queries);
}
