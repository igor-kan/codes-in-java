package com.igorkan.modules.coin_change_java_d1224;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        int[] coins = {1, 5, 10, 25};
        for (int it = 0; it < 200; ++it) sink += c.minCoins(coins, 37);
        long ns = System.nanoTime() - t0;
        System.out.println("coin_change_java_d1224 ns=" + ns + " sink=" + sink);
    }
}
