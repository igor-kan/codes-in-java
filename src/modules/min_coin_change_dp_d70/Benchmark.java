package com.igorkan.modules.min_coin_change_dp_d70;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int[] coins = {1, 3, 4, 7, 11, 13};
    for (int rep = 0; rep < 5000; rep++) {
        sink += core.minCoins(coins, 240).coins();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("min_coin_change_dp_d70 ns=" + ns + " sink=" + sink);
    }
}
