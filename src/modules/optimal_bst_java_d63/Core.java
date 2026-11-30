package com.igorkan.modules.optimal_bst_java_d63;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.BstSolution solve(long[] frequencies) {
        if (frequencies == null) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "null frequencies");
        }
        int n = frequencies.length;
        if (n == 0) {
            return new Types.BstSolution(0L, 0);
        }
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            if (frequencies[i] < 0L) {
                throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "negative frequency");
            }
            prefix[i + 1] = prefix[i] + frequencies[i];
        }
        long[][] dp = new long[n + 2][n + 2];
        int[][] root = new int[n + 2][n + 2];
        for (int i = 1; i <= n; i++) {
            dp[i][i] = frequencies[i - 1];
            root[i][i] = i;
        }
        for (int length = 2; length <= n; length++) {
            for (int i = 1; i + length - 1 <= n; i++) {
                int j = i + length - 1;
                long sum = prefix[j] - prefix[i - 1];
                long best = Long.MAX_VALUE;
                int bestRoot = i;
                int lo = root[i][j - 1];
                int hi = root[i + 1][j];
                if (lo < i) {
                    lo = i;
                }
                if (hi > j) {
                    hi = j;
                }
                for (int r = lo; r <= hi; r++) {
                    long value = dp[i][r - 1] + dp[r + 1][j] + sum;
                    if (value < best) {
                        best = value;
                        bestRoot = r;
                    }
                }
                dp[i][j] = best;
                root[i][j] = bestRoot;
            }
        }
        return new Types.BstSolution(dp[1][n], root[1][n]);
    }
}
