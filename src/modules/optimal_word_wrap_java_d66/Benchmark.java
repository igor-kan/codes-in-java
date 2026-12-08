package com.igorkan.modules.optimal_word_wrap_java_d66;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    long[] lengths = new long[120];
    for (int i = 0; i < lengths.length; i++) {
        lengths[i] = 1L + (long) (i % 7);
    }
    long width = 24L;
    for (int rep = 0; rep < 200; rep++) {
        sink += core.wrap(lengths, width).cost();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("optimal_word_wrap_java_d66 ns=" + ns + " sink=" + sink);
    }
}
