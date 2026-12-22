package com.igorkan.modules.burst_balloons_interval_d72;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int[] balloons = {3, 1, 5, 8, 2, 7, 4, 9, 6, 10};
    for (int rep = 0; rep < 400; rep++) {
        sink += core.maxBurst(balloons).maxCoins();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("burst_balloons_interval_d72 ns=" + ns + " sink=" + sink);
    }
}
