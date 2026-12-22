package com.igorkan.modules.coin_game_minimax_d72;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int[] coins = {8, 15, 3, 7, 20, 2, 11, 6, 9, 4, 13, 5};
    for (int rep = 0; rep < 2500; rep++) {
        sink += core.optimalPlay(coins).firstScore();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("coin_game_minimax_d72 ns=" + ns + " sink=" + sink);
    }
}
