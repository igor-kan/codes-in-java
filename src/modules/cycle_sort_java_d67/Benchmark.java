package com.igorkan.modules.cycle_sort_java_d67;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    long[] values = new long[200];
    for (int i = 0; i < values.length; i++) {
        values[i] = (i * 37L + 11L) % 200L;
    }
    for (int rep = 0; rep < 200; rep++) {
        long[] buffer = values.clone();
        sink += core.sort(buffer).writes();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("cycle_sort_java_d67 ns=" + ns + " sink=" + sink);
    }
}
