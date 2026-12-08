package com.igorkan.modules.cycle_sort_java_d67;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 424242L;
    for (int trial = 0; trial < 150; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 40L);
        long[] values = new long[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            values[i] = Math.floorMod(seed, 21L) - 10L;
        }
        long[] original = values.clone();
        Types.SortStats stats = core.sort(values);
        long[] expected = original.clone();
        for (int i = 1; i < expected.length; i++) {
            long key = expected[i];
            int j = i - 1;
            while (j >= 0 && expected[j] > key) {
                expected[j + 1] = expected[j];
                j--;
            }
            expected[j + 1] = key;
        }
        for (int i = 0; i < n; i++) {
            if (values[i] != expected[i]) {
                throw new AssertionError("trial " + trial + " index " + i);
            }
        }
        long sum = 0L;
        long originalSum = 0L;
        for (int i = 0; i < n; i++) {
            sum += values[i];
            originalSum += original[i];
        }
        if (sum != originalSum) {
            throw new AssertionError("trial " + trial + " sum changed");
        }
        if (stats.writes() > n * n) {
            throw new AssertionError("trial " + trial + " writes bound");
        }
    }
    }
}
