package com.igorkan.modules.extended_gcd_java_d69;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 690300L;
    for (int trial = 0; trial < 300; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long a = Math.floorMod(seed, 2000001L) - 1000000L;
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long b = Math.floorMod(seed, 2000001L) - 1000000L;
        Types.GCDResult result = core.extendedGCD(a, b);
        long x = Math.abs(a);
        long y = Math.abs(b);
        while (y != 0L) {
            long next = x % y;
            x = y;
            y = next;
        }
        if (result.gcd() != x) {
            throw new AssertionError("trial " + trial + " gcd " + result.gcd() + " want " + x);
        }
        if (a * result.x() + b * result.y() != result.gcd()) {
            throw new AssertionError("trial " + trial + " identity");
        }
        if (result.gcd() < 0L) {
            throw new AssertionError("trial " + trial + " sign");
        }
        if (result.gcd() != 0L && (a % result.gcd() != 0L || b % result.gcd() != 0L)) {
            throw new AssertionError("trial " + trial + " divisibility");
        }
    }
    }
}
