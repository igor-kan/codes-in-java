package com.igorkan.modules.mo_offline_distinct_java_d65;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
        int n = 4096;
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = (i * 37) % 251;
        }
        Types.RangeQuery[] queries = new Types.RangeQuery[1024];
        for (int i = 0; i < queries.length; i++) {
            int left = (i * 53) % n;
            int right = Math.min(n - 1, left + (i * 97) % 512);
            queries[i] = new Types.RangeQuery(left, right);
        }
        Types.QueryResult[] results = core.distinctCounts(values, queries);
        long acc = 0L;
        for (Types.QueryResult result : results) {
            acc += result.distinct();
        }
        sink += acc;
        long ns = System.nanoTime() - t0;
        System.out.println("mo_offline_distinct_java_d65 ns=" + ns + " sink=" + sink);
    }
}
