package com.igorkan.modules.knapsack_01_java_d1223;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        int[] w = {2, 3, 4, 5}; long[] v = {3, 4, 5, 6};
        for (int it = 0; it < 200; ++it) sink += c.maxValue(8, w, v);
        long ns = System.nanoTime() - t0;
        System.out.println("knapsack_01_java_d1223 ns=" + ns + " sink=" + sink);
    }
}
