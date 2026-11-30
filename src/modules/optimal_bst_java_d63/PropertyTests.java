package com.igorkan.modules.optimal_bst_java_d63;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
        long seed = 0x123456789abcdefL;
        for (int trial = 0; trial < 10; trial++) {
            int n = 1 + trial;
            long[] freq = new long[n];
            long[] prefix = new long[n + 1];
            for (int i = 0; i < n; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                freq[i] = (seed >>> 36) % 50L;
                prefix[i + 1] = prefix[i] + freq[i];
            }
            long[][] dp = new long[n + 2][n + 2];
            for (int i = 1; i <= n; i++) {
                dp[i][i] = freq[i - 1];
            }
            for (int length = 2; length <= n; length++) {
                for (int i = 1; i + length - 1 <= n; i++) {
                    int j = i + length - 1;
                    long sum = prefix[j] - prefix[i - 1];
                    long best = Long.MAX_VALUE;
                    for (int r = i; r <= j; r++) {
                        long value = dp[i][r - 1] + dp[r + 1][j] + sum;
                        if (value < best) {
                            best = value;
                        }
                    }
                    dp[i][j] = best;
                }
            }
            Types.BstSolution solution = core.solve(freq);
            if (solution.cost() != dp[1][n]) {
                throw new AssertionError("trial " + trial + " cost mismatch");
            }
            if (solution.root() < 1 || solution.root() > n) {
                throw new AssertionError("root outside interval");
            }
        }
    }
}
