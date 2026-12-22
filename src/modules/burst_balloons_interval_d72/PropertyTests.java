package com.igorkan.modules.burst_balloons_interval_d72;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    class Brute {
        long solve(int[] values) {
            int n = values.length;
            if (n == 0) {
                return 0L;
            }
            long best = Long.MIN_VALUE;
            for (int k = 0; k < n; k++) {
                int leftVal = k == 0 ? 1 : values[k - 1];
                int rightVal = k == n - 1 ? 1 : values[k + 1];
                int[] rest = new int[n - 1];
                int pos = 0;
                for (int i = 0; i < n; i++) {
                    if (i != k) {
                        rest[pos++] = values[i];
                    }
                }
                long value = (long) leftVal * (long) values[k] * (long) rightVal + solve(rest);
                if (value > best) {
                    best = value;
                }
            }
            return best;
        }
    }
    Brute brute = new Brute();
    long seed = 720100L;
    for (int trial = 0; trial < 80; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = 1 + (int) ((seed >>> 1) % 6L);
        int[] balloons = new int[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            balloons[i] = (int) ((seed >>> 1) % 6L);
        }
        long want = brute.solve(balloons);
        Types.BurstResult got = core.maxBurst(balloons);
        if (got.maxCoins() != want) {
            throw new AssertionError("trial " + trial + " got " + got.maxCoins() + " want " + want);
        }
        if (got.balloonCount() != n) {
            throw new AssertionError("trial " + trial + " count mismatch");
        }
        if (got.maxCoins() < 0L) {
            throw new AssertionError("trial " + trial + " negative result");
        }
        long sum = 0L;
        for (int v : balloons) {
            sum += v;
        }
        if (got.maxCoins() < sum) {
            throw new AssertionError("trial " + trial + " below trivial lower bound");
        }
    }
    }
}
