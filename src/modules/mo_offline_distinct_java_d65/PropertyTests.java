package com.igorkan.modules.mo_offline_distinct_java_d65;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        long seed = 135791113L;
        for (int trial = 0; trial < 40; trial++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int n = 1 + (int) ((seed >>> 3) % 30L);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                values[i] = (int) ((seed >>> 5) % 10L);
            }
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int m = 1 + (int) ((seed >>> 7) % 20L);
            Types.RangeQuery[] queries = new Types.RangeQuery[m];
            for (int i = 0; i < m; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int left = (int) ((seed >>> 9) % (long) n);
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int right = (int) ((seed >>> 9) % (long) n);
                if (left > right) {
                    int swap = left;
                    left = right;
                    right = swap;
                }
                queries[i] = new Types.RangeQuery(left, right);
            }
            Core core = new Core();
            Types.QueryResult[] answers = core.distinctCounts(values, queries);
            for (int i = 0; i < m; i++) {
                java.util.HashSet<Integer> unique = new java.util.HashSet<>();
                for (int index = queries[i].left(); index <= queries[i].right(); index++) {
                    unique.add(values[index]);
                }
                if (answers[i].distinct() != unique.size()) {
                    throw new AssertionError("trial " + trial + " query " + i);
                }
                if (answers[i].left() != queries[i].left() || answers[i].right() != queries[i].right()) {
                    throw new AssertionError("trial " + trial + " bounds order " + i);
                }
            }
        }
    }
}
