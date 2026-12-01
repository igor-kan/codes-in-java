package com.igorkan.modules.segmented_sieve_java_d64;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        class Primality {
        boolean test(int value) {
            if (value < 2) {
                return false;
            }
            for (int d = 2; (long) d * d <= value; d++) {
                if (value % d == 0) {
                    return false;
                }
            }
            return true;
        }
    }
    Core core = new Core();
    Primality primality = new Primality();
    long seed = 0x2545f4914f6cdd1dL;
    for (int trial = 0; trial < 30; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int low = (int) ((seed >>> 9) % 4000L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int width = (int) ((seed >>> 15) % 160L);
        int high = low + width;
        Types.SieveResult result = core.primesInRange(low, high);
        int expectedCount = 0;
        int previous = Integer.MIN_VALUE;
        for (int value = low; value <= high; value++) {
            if (primality.test(value)) {
                expectedCount++;
            }
        }
        if (result.count() != expectedCount || result.primes().length != expectedCount) {
            throw new AssertionError("trial " + trial + " count " + result.count() + " != " + expectedCount);
        }
        for (int value : result.primes()) {
            if (value < low || value > high || !primality.test(value)) {
                throw new AssertionError("trial " + trial + " bad prime " + value);
            }
            if (previous != Integer.MIN_VALUE && value <= previous) {
                throw new AssertionError("trial " + trial + " primes not ordered");
            }
            previous = value;
        }
    }
    }
}
