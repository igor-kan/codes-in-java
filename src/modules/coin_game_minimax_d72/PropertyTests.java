package com.igorkan.modules.coin_game_minimax_d72;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    class Brute {
        long difference(int[] coins, int left, int right) {
            if (left > right) {
                return 0L;
            }
            if (left == right) {
                return coins[left];
            }
            long takeLeft = (long) coins[left] - difference(coins, left + 1, right);
            long takeRight = (long) coins[right] - difference(coins, left, right - 1);
            return Math.max(takeLeft, takeRight);
        }
    }
    Brute brute = new Brute();
    long seed = 720600L;
    for (int trial = 0; trial < 150; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = 1 + (int) ((seed >>> 1) % 11L);
        int[] coins = new int[n];
        long total = 0L;
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            coins[i] = (int) ((seed >>> 1) % 25L);
            total += coins[i];
        }
        long diff = brute.difference(coins, 0, n - 1);
        long wantFirst = (total + diff) / 2L;
        Types.CoinGameResult got = core.optimalPlay(coins);
        if (got.firstScore() != wantFirst || got.secondScore() != total - wantFirst) {
            throw new AssertionError("trial " + trial + " got " + got + " want first " + wantFirst);
        }
        if (got.firstScore() + got.secondScore() != total) {
            throw new AssertionError("trial " + trial + " sum mismatch");
        }
        if (got.firstScore() < 0L || got.secondScore() < 0L) {
            throw new AssertionError("trial " + trial + " negative score");
        }
        if ((n & 1) == 0 && got.firstScore() < got.secondScore()) {
            throw new AssertionError("trial " + trial + " even length first player disadvantage");
        }
    }
    }
}
