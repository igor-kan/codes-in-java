package com.igorkan.modules.stock_k_transactions_dp_d72;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.ProfitResult maxProfit(int[] prices, int k) {
        int n = prices.length;
        if (n < 2 || k <= 0) {
            return new Types.ProfitResult(0L, k);
        }
        if (k >= n / 2) {
            long total = 0L;
            for (int i = 1; i < n; i++) {
                if (prices[i] > prices[i - 1]) {
                    total += (long) prices[i] - (long) prices[i - 1];
                }
            }
            return new Types.ProfitResult(total, k);
        }
        long negInf = Long.MIN_VALUE / 4L;
        long[] buy = new long[k + 1];
        long[] sell = new long[k + 1];
        Arrays.fill(buy, negInf);
        for (int price : prices) {
            for (int j = k; j >= 1; j--) {
                long candidateBuy = sell[j - 1] - (long) price;
                if (candidateBuy > buy[j]) {
                    buy[j] = candidateBuy;
                }
                long candidateSell = buy[j] + (long) price;
                if (candidateSell > sell[j]) {
                    sell[j] = candidateSell;
                }
            }
        }
        return new Types.ProfitResult(sell[k], k);
    }
}
