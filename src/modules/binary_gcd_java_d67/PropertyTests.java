package com.igorkan.modules.binary_gcd_java_d67;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 314159L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long a = Math.floorMod(seed, 1000000L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long b = Math.floorMod(seed, 1000000L);
        long got = core.gcd(a, b);
        long x = a;
        long y = b;
        while (y != 0L) {
            long t = x % y;
            x = y;
            y = t;
        }
        if (got != x) {
            throw new AssertionError("trial " + trial + " gcd(" + a + "," + b + ")");
        }
        if (got != 0L) {
            if (a % got != 0L || b % got != 0L) {
                throw new AssertionError("trial " + trial + " divisibility");
            }
        }
    }
    long largeA = 123456789L;
    long largeB = 987654321L;
    long x = largeA;
    long y = largeB;
    while (y != 0L) {
        long t = x % y;
        x = y;
        y = t;
    }
    if (core.gcd(largeA, largeB) != x) {
        throw new AssertionError("large pair mismatch");
    }
    }
}
