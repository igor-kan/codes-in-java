package com.igorkan.modules.matrix_chain_order_java_d64;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.ChainResult solve(long[] dimensions) {
        if (dimensions == null || dimensions.length == 0) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "dimensions required");
        }
        for (long d : dimensions) {
            if (d <= 0L) {
                throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "dimensions must be positive");
            }
        }
        int n = dimensions.length - 1;
        if (n <= 1) {
            return new Types.ChainResult(0L, -1);
        }
        long[][] dp = new long[n][n];
        int[][] split = new int[n][n];
        for (int i = 0; i < n; i++) {
            split[i][i] = i;
        }
        for (int length = 2; length <= n; length++) {
            for (int i = 0; i + length - 1 < n; i++) {
                int j = i + length - 1;
                long best = Long.MAX_VALUE;
                int bestSplit = i;
                for (int k = i; k < j; k++) {
                    long candidate = dp[i][k] + dp[k + 1][j]
                            + dimensions[i] * dimensions[k + 1] * dimensions[j + 1];
                    if (candidate < best) {
                        best = candidate;
                        bestSplit = k;
                    }
                }
                dp[i][j] = best;
                split[i][j] = bestSplit;
            }
        }
        return new Types.ChainResult(dp[0][n - 1], split[0][n - 1]);
    }
}
