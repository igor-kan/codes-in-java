package com.igorkan.modules.xor_linear_basis_java_d65;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
        long seed = 123456789L;
        for (int trial = 0; trial < 40; trial++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int n = 1 + (int) ((seed >>> 3) % 8L);
            long[] values = new long[n];
            for (int i = 0; i < n; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                values[i] = seed & 1023L;
            }
            java.util.HashSet<Long> xors = new java.util.HashSet<>();
            int limit = 1 << n;
            for (int mask = 0; mask < limit; mask++) {
                long value = 0L;
                for (int bit = 0; bit < n; bit++) {
                    if ((mask & (1 << bit)) != 0) {
                        value ^= values[bit];
                    }
                }
                xors.add(value);
            }
            int expectedRank = 0;
            while ((1L << expectedRank) < xors.size()) {
                expectedRank++;
            }
            long expectedMax = 0L;
            for (long value : xors) {
                expectedMax = Math.max(expectedMax, value);
            }
            if (core.basisRank(values) != expectedRank) {
                throw new AssertionError("trial " + trial + " rank mismatch");
            }
            if (core.maxSubsetXor(values) != expectedMax) {
                throw new AssertionError("trial " + trial + " max mismatch");
            }
        }
    }
}
