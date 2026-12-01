package com.igorkan.modules.matrix_chain_order_java_d64;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        class Brute {
        long solve(long[] dimensions, int i, int j) {
            if (i == j) {
                return 0L;
            }
            long best = Long.MAX_VALUE;
            for (int k = i; k < j; k++) {
                long candidate = solve(dimensions, i, k) + solve(dimensions, k + 1, j)
                        + dimensions[i] * dimensions[k + 1] * dimensions[j + 1];
                if (candidate < best) {
                    best = candidate;
                }
            }
            return best;
        }
    }
    Core core = new Core();
    long seed = 0x0123456789abcdefL;
    for (int trial = 0; trial < 12; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int matrices = 1 + (int) ((seed >>> 8) % 6L);
        long[] dimensions = new long[matrices + 1];
        for (int i = 0; i <= matrices; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            dimensions[i] = 1L + ((seed >>> 20) % 19L);
        }
        Types.ChainResult result = core.solve(dimensions);
        long expected = new Brute().solve(dimensions, 0, matrices - 1);
        if (result.cost() != expected) {
            throw new AssertionError("trial " + trial + " cost " + result.cost() + " != " + expected);
        }
        if (matrices > 1 && (result.root() < 0 || result.root() >= matrices - 1)) {
            throw new AssertionError("trial " + trial + " root out of range " + result.root());
        }
        if (result.cost() < 0L) {
            throw new AssertionError("negative cost");
        }
    }
    }
}
