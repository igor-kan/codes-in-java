package com.igorkan.modules.knapsack_01_java_d1223;

import java.util.*;

public final class Core implements Contract {
    @Override public long maxValue(int capacity, int[] weights, long[] values) {
        long[] dp = new long[capacity + 1];
        for (int i = 0; i < weights.length; ++i) {
            int w = weights[i]; long v = values[i];
            for (int c = capacity; c >= w; --c) {
                if (dp[c - w] + v > dp[c]) dp[c] = dp[c - w] + v;
            }
        }
        return dp[capacity];
    }
}
