package com.igorkan.modules.min_coin_change_dp_d70;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    final class Bfs {
        int run(int[] coins, int amount) {
            if (amount < 0) {
                return -1;
            }
            int[] dist = new int[amount + 1];
            Arrays.fill(dist, -1);
            dist[0] = 0;
            ArrayDeque<Integer> queue = new ArrayDeque<>();
            queue.add(0);
            while (!queue.isEmpty()) {
                int cur = queue.poll();
                for (int coin : coins) {
                    if (coin <= 0) {
                        continue;
                    }
                    int next = cur + coin;
                    if (next <= amount && dist[next] == -1) {
                        dist[next] = dist[cur] + 1;
                        queue.add(next);
                    }
                }
            }
            return dist[amount];
        }
    }
    Bfs bfs = new Bfs();
    long seed = 700300L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int coinCount = 1 + (int) ((seed >>> 1) % 4L);
        int[] coins = new int[coinCount];
        for (int i = 0; i < coinCount; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            coins[i] = 1 + (int) ((seed >>> 1) % 8L);
        }
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int amount = (int) ((seed >>> 1) % 31L);
        Types.CoinChangeResult got = core.minCoins(coins, amount);
        int want = bfs.run(coins, amount);
        if (got.feasible() != (want >= 0)) {
            throw new AssertionError("trial " + trial + " feasible");
        }
        if (got.feasible()) {
            if (got.coins() != want) {
                throw new AssertionError("trial " + trial + " coins " + got.coins() + " want " + want);
            }
            if (amount > 0 && got.coins() < 1) {
                throw new AssertionError("trial " + trial + " non-positive");
            }
            if (amount > 0 && got.coins() > amount) {
                throw new AssertionError("trial " + trial + " coin bound");
            }
        } else if (got.coins() != 0) {
            throw new AssertionError("trial " + trial + " infeasible coins");
        }
    }
    }
}
