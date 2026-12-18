package com.igorkan.modules.distinct_subsequences_dp_d71;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 710100L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 11L);
        char[] chars = new char[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            chars[i] = (char) ('a' + ((seed >>> 1) % 4L));
        }
        String text = new String(chars);
        HashSet<String> seen = new HashSet<>();
        for (int mask = 0; mask < (1 << n); mask++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    sb.append(chars[i]);
                }
            }
            seen.add(sb.toString());
        }
        long want = seen.size();
        Types.DistinctResult got = core.countDistinct(text);
        if (got.count() != want) {
            throw new AssertionError("trial " + trial + " count " + got.count() + " want " + want);
        }
        if (got.sealed()) {
            throw new AssertionError("trial " + trial + " saturated");
        }
        if (n == 0 && got.count() != 1L) {
            throw new AssertionError("trial " + trial + " empty count");
        }
        if (n > 0 && got.count() < 2L) {
            throw new AssertionError("trial " + trial + " non-positive growth");
        }
    }
    for (int n = 1; n <= 20; n++) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append('x');
        }
        if (core.countDistinct(sb.toString()).count() != (long) (n + 1)) {
            throw new AssertionError("repeated length " + n);
        }
    }
    }
}
