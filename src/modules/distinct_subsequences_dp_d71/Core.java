package com.igorkan.modules.distinct_subsequences_dp_d71;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.DistinctResult countDistinct(String text) {
        final long limit = 1L << 60;
        int n = text.length();
        long[] dp = new long[n + 1];
        dp[0] = 1L;
        int[] last = new int[256];
        Arrays.fill(last, -1);
        boolean sealed = false;
        for (int i = 1; i <= n; i++) {
            int c = text.charAt(i - 1);
            long value = dp[i - 1] * 2L;
            if (last[c] >= 0) {
                value -= dp[last[c]];
            }
            if (value > limit) {
                value = limit;
                sealed = true;
            }
            dp[i] = value;
            last[c] = i - 1;
        }
        return new Types.DistinctResult(dp[n], sealed);
    }
}
