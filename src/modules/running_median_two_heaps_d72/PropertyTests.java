package com.igorkan.modules.running_median_two_heaps_d72;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 720700L;
    for (int trial = 0; trial < 180; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 21L);
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            values[i] = (int) ((seed >>> 1) % 41L) - 20;
        }
        Types.MedianSeries got = core.runningMedians(values);
        if (got.medians().length != n) {
            throw new AssertionError("trial " + trial + " length mismatch");
        }
        for (int len = 1; len <= n; len++) {
            int[] prefix = Arrays.copyOf(values, len);
            Arrays.sort(prefix);
            double want = (len & 1) == 1
                ? (double) prefix[len / 2]
                : ((long) prefix[len / 2 - 1] + (long) prefix[len / 2]) / 2.0;
            if (got.medians()[len - 1] != want) {
                throw new AssertionError("trial " + trial + " prefix " + len + " got "
                    + got.medians()[len - 1] + " want " + want);
            }
            if (got.medians()[len - 1] < prefix[0] || got.medians()[len - 1] > prefix[len - 1]) {
                throw new AssertionError("trial " + trial + " median outside range");
            }
        }
    }
    }
}
