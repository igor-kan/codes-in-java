package com.igorkan.modules.sqrt_decomposition_java_d65;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        long seed = 987654321L;
        for (int trial = 0; trial < 40; trial++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int n = 1 + (int) ((seed >>> 2) % 30L);
            int[] data = new int[n];
            long[] reference = new long[n];
            for (int i = 0; i < n; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                data[i] = (int) (seed % 41L) - 20;
                reference[i] = data[i];
            }
            Core core = new Core();
            Types.SqrtArray array = core.build(data);
            for (int op = 0; op < 40; op++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int left = (int) ((seed >>> 4) % (long) n);
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int right = (int) ((seed >>> 4) % (long) n);
                if (left > right) {
                    int swap = left;
                    left = right;
                    right = swap;
                }
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                if (((seed >>> 6) & 1L) == 0L) {
                    long delta = (seed % 21L) - 10L;
                    core.rangeAdd(array, left, right, delta);
                    for (int i = left; i <= right; i++) {
                        reference[i] += delta;
                    }
                } else {
                    long expected = 0L;
                    for (int i = left; i <= right; i++) {
                        expected += reference[i];
                    }
                    if (core.rangeSum(array, left, right) != expected) {
                        throw new AssertionError("trial " + trial + " query mismatch");
                    }
                }
            }
            for (int i = 0; i < n; i++) {
                if (core.rangeSum(array, i, i) != reference[i]) {
                    throw new AssertionError("trial " + trial + " element " + i);
                }
            }
        }
    }
}
