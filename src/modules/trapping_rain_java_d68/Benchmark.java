package com.igorkan.modules.trapping_rain_java_d68;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int[] heights = new int[2048];
    for (int i = 0; i < heights.length; i++) {
        heights[i] = (int) ((i * 53L + 17L) % 500L);
    }
    for (int rep = 0; rep < 2000; rep++) {
        sink += core.trapped(heights).volume();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("trapping_rain_java_d68 ns=" + ns + " sink=" + sink);
    }
}
