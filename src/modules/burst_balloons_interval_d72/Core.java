package com.igorkan.modules.burst_balloons_interval_d72;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.BurstResult maxBurst(int[] balloons) {
        int n = balloons.length;
        if (n == 0) {
            return new Types.BurstResult(0L, 0);
        }
        int m = n + 2;
        int[] padded = new int[m];
        padded[0] = 1;
        padded[m - 1] = 1;
        for (int i = 0; i < n; i++) {
            padded[i + 1] = balloons[i];
        }
        long[][] dp = new long[m][m];
        for (int len = 2; len < m; len++) {
            for (int left = 0; left + len < m; left++) {
                int right = left + len;
                long best = Long.MIN_VALUE;
                for (int last = left + 1; last < right; last++) {
                    long gain = (long) padded[left] * (long) padded[last] * (long) padded[right];
                    long candidate = dp[left][last] + dp[last][right] + gain;
                    if (candidate > best) {
                        best = candidate;
                    }
                }
                dp[left][right] = best;
            }
        }
        return new Types.BurstResult(dp[0][m - 1], n);
    }
}
