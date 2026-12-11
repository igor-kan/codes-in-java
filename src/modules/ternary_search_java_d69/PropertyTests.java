package com.igorkan.modules.ternary_search_java_d69;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 690400L;
    for (int trial = 0; trial < 300; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = 1 + (int) ((seed >>> 1) % 40L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int peak = (int) ((seed >>> 1) % n);
        long[] values = new long[n];
        values[peak] = n + 10;
        for (int i = peak - 1; i >= 0; i--) {
            values[i] = values[i + 1] - 1L;
        }
        for (int i = peak + 1; i < n; i++) {
            values[i] = values[i - 1] - 1L;
        }
        Types.PeakResult result = core.ternarySearchMax(values);
        if (result.index() != peak) {
            throw new AssertionError("trial " + trial + " index " + result.index() + " want " + peak);
        }
        if (result.value() != values[peak]) {
            throw new AssertionError("trial " + trial + " value");
        }
        for (long value : values) {
            if (result.value() < value) {
                throw new AssertionError("trial " + trial + " not maximal");
            }
        }
    }
    }
}
