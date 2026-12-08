package com.igorkan.modules.stirling_bell_java_d66;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    for (int n = 0; n <= 8; n++) {
        long rowSum = 0L;
        for (int k = 0; k <= n; k++) {
            if (k > 0) {
                long surj = 0L;
                for (int j = 0; j <= k; j++) {
                    long c = 1L;
                    for (int t = 1; t <= j; t++) {
                        c = c * (k - t + 1) / t;
                    }
                    long p = 1L;
                    for (int t = 0; t < n; t++) {
                        p *= (k - j);
                    }
                    long term = c * p;
                    if (j % 2 == 0) {
                        surj += term;
                    } else {
                        surj -= term;
                    }
                }
                long fact = 1L;
                for (int t = 2; t <= k; t++) {
                    fact *= t;
                }
                if (core.secondKind(n, k) != surj / fact) {
                    throw new AssertionError("S(" + n + "," + k + ")");
                }
            }
            rowSum += core.firstKind(n, k);
        }
        long factorial = 1L;
        for (int t = 2; t <= n; t++) {
            factorial *= t;
        }
        if (rowSum != factorial) {
            throw new AssertionError("first-kind row " + n);
        }
        long bellSum = 0L;
        for (int k = 0; k <= n; k++) {
            bellSum += core.secondKind(n, k);
        }
        if (core.bell(n) != bellSum) {
            throw new AssertionError("B(" + n + ")");
        }
    }
    long seed = 14142135L;
    for (int trial = 0; trial < 40; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) Math.floorMod(seed, 21L);
        long convolution = 0L;
        for (int k = 0; k <= n; k++) {
            long c = 1L;
            for (int t = 1; t <= k; t++) {
                c = c * (n - t + 1) / t;
            }
            convolution += c * core.bell(k);
        }
        if (convolution != core.bell(n + 1)) {
            throw new AssertionError("trial " + trial + " Bell convolution");
        }
    }
    }
}
