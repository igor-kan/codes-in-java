package com.igorkan.modules.coin_game_minimax_d72;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.CoinGameResult optimalPlay(int[] coins) {
        int n = coins.length;
        if (n == 0) {
            return new Types.CoinGameResult(0L, 0L);
        }
        long total = 0L;
        for (int coin : coins) {
            total += (long) coin;
        }
        long[][] dp = new long[n][n];
        for (int i = 0; i < n; i++) {
            dp[i][i] = coins[i];
        }
        for (int len = 2; len <= n; len++) {
            for (int left = 0; left + len <= n; left++) {
                int right = left + len - 1;
                long takeLeft = (long) coins[left] - dp[left + 1][right];
                long takeRight = (long) coins[right] - dp[left][right - 1];
                dp[left][right] = Math.max(takeLeft, takeRight);
            }
        }
        long difference = dp[0][n - 1];
        long first = (total + difference) / 2L;
        long second = total - first;
        return new Types.CoinGameResult(first, second);
    }
}
