package com.igorkan.modules.optimal_word_wrap_java_d66;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.WrapResult wrap(long[] lengths, long width) {
        int n = lengths.length;
        if (n == 0) {
            return new Types.WrapResult(0L, new int[0]);
        }
        for (long l : lengths) {
            if (l < 0L || l > width) {
                return new Types.WrapResult(-1L, new int[0]);
            }
        }
        final long inf = 1L << 60;
        long[] dp = new long[n + 1];
        int[] next = new int[n + 1];
        java.util.Arrays.fill(dp, inf);
        for (int i = 0; i <= n; i++) {
            next[i] = i;
        }
        dp[n] = 0L;
        for (int i = n - 1; i >= 0; i--) {
            long lineLen = 0L;
            for (int j = i; j < n; j++) {
                if (j == i) {
                    lineLen = lengths[j];
                } else {
                    lineLen += 1L + lengths[j];
                }
                if (lineLen > width) {
                    break;
                }
                long extra = 0L;
                if (j != n - 1) {
                    long slack = width - lineLen;
                    extra = slack * slack;
                }
                long candidate = extra + dp[j + 1];
                if (candidate < dp[i]) {
                    dp[i] = candidate;
                    next[i] = j + 1;
                }
            }
        }
        if (dp[0] >= inf) {
            return new Types.WrapResult(-1L, new int[0]);
        }
        int[] buffer = new int[n];
        int count = 0;
        int position = 0;
        while (position < n) {
            buffer[count++] = position;
            int step = next[position];
            if (step <= position) {
                break;
            }
            position = step;
        }
        int[] breaks = java.util.Arrays.copyOf(buffer, count);
        return new Types.WrapResult(dp[0], breaks);
    }
}
