package com.igorkan.modules.stock_k_transactions_dp_d72;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    class Brute {
        long best(int[] prices, int day, int holding, int remaining) {
            int n = prices.length;
            if (day >= n) {
                return 0L;
            }
            long bestValue = best(prices, day + 1, holding, remaining);
            if (holding == 0) {
                if (remaining > 0) {
                    long buyThen = -(long) prices[day] + best(prices, day + 1, 1, remaining);
                    if (buyThen > bestValue) {
                        bestValue = buyThen;
                    }
                }
            } else {
                long sellThen = (long) prices[day] + best(prices, day + 1, 0, remaining - 1);
                if (sellThen > bestValue) {
                    bestValue = sellThen;
                }
            }
            return bestValue;
        }
    }
    Brute brute = new Brute();
    long seed = 720200L;
    for (int trial = 0; trial < 90; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 9L);
        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            prices[i] = (int) ((seed >>> 1) % 20L);
        }
        int k = 1 + (int) ((seed >>> 1) % 4L);
        long want = brute.best(prices, 0, 0, k);
        Types.ProfitResult got = core.maxProfit(prices, k);
        if (got.maxProfit() != want) {
            throw new AssertionError("trial " + trial + " got " + got.maxProfit() + " want " + want);
        }
        if (got.maxProfit() < 0L) {
            throw new AssertionError("trial " + trial + " negative profit");
        }
        long previous = 0L;
        for (int kk = 1; kk <= k; kk++) {
            long value = core.maxProfit(prices, kk).maxProfit();
            if (value < previous) {
                throw new AssertionError("trial " + trial + " non-monotone in k");
            }
            previous = value;
        }
        if (k >= n / 2) {
            long sumGains = 0L;
            for (int i = 1; i < n; i++) {
                if (prices[i] > prices[i - 1]) {
                    sumGains += (long) prices[i] - (long) prices[i - 1];
                }
            }
            if (got.maxProfit() != sumGains) {
                throw new AssertionError("trial " + trial + " large k mismatch");
            }
        }
    }
    }
}
