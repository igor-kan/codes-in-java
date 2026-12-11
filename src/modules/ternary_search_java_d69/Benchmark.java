package com.igorkan.modules.ternary_search_java_d69;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    long[] values = new long[512];
    int peak = 300;
    values[peak] = 100000L;
    for (int i = peak - 1; i >= 0; i--) {
        values[i] = values[i + 1] - 1L;
    }
    for (int i = peak + 1; i < values.length; i++) {
        values[i] = values[i - 1] - 1L;
    }
    for (int rep = 0; rep < 5000; rep++) {
        sink += core.ternarySearchMax(values).index();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("ternary_search_java_d69 ns=" + ns + " sink=" + sink);
    }
}
