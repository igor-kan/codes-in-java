package com.igorkan.modules.running_median_two_heaps_d72;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int[] values = new int[64];
    for (int i = 0; i < values.length; i++) {
        values[i] = ((i * 29) % 101) - 50;
    }
    for (int rep = 0; rep < 1200; rep++) {
        double[] medians = core.runningMedians(values).medians();
        sink += (long) medians[medians.length - 1];
    }
        long ns = System.nanoTime() - t0;
        System.out.println("running_median_two_heaps_d72 ns=" + ns + " sink=" + sink);
    }
}
