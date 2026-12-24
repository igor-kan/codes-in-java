package com.igorkan.modules.coin_change_java_d1224;

import java.util.*;

public final class Core implements Contract {
    @Override public int minCoins(int[] coins, int amount) {
        int inf = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, inf);
        dp[0] = 0;
        for (int a = 1; a <= amount; ++a) {
            for (int c : coins) if (c <= a && dp[a - c] + 1 < dp[a]) dp[a] = dp[a - c] + 1;
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
}
