package com.igorkan.modules.max_product_subarray_java_d69;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 690100L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 9L);
        long[] values = new long[n];
        long maxElement = 0L;
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            values[i] = ((seed >>> 1) % 5L) - 2L;
            if (i == 0 || values[i] > maxElement) {
                maxElement = values[i];
            }
        }
        long want = 0L;
        boolean have = false;
        for (int start = 0; start < n; start++) {
            long product = 1L;
            for (int end = start; end < n; end++) {
                product *= values[end];
                if (!have || product > want) {
                    want = product;
                    have = true;
                }
            }
        }
        long got = core.maxProduct(values);
        if (got != want) {
            throw new AssertionError("trial " + trial + " product " + got + " want " + want);
        }
        if (n > 0 && got < maxElement) {
            throw new AssertionError("trial " + trial + " below maximum element");
        }
        long[] reversed = new long[n];
        for (int i = 0; i < n; i++) {
            reversed[i] = values[n - 1 - i];
        }
        if (core.maxProduct(reversed) != got) {
            throw new AssertionError("trial " + trial + " reversal changed answer");
        }
    }
    }
}
