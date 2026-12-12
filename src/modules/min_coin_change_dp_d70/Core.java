package com.igorkan.modules.min_coin_change_dp_d70;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.CoinChangeResult minCoins(int[] coins, int amount) {
        if (amount < 0) {
            return new Types.CoinChangeResult(0, false);
        }
        final int unreachable = Integer.MAX_VALUE;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, unreachable);
        dp[0] = 0;
        for (int value = 1; value <= amount; value++) {
            for (int coin : coins) {
                if (coin <= 0 || coin > value) {
                    continue;
                }
                int prev = dp[value - coin];
                if (prev != unreachable && prev + 1 < dp[value]) {
                    dp[value] = prev + 1;
                }
            }
        }
        if (dp[amount] == unreachable) {
            return new Types.CoinChangeResult(0, false);
        }
        return new Types.CoinChangeResult(dp[amount], true);
    }
}
