package com.igorkan.modules.optimal_bst_java_d63;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        long[] freq = new long[64];
        for (int i = 0; i < freq.length; i++) {
            freq[i] = (i * 37L + 11L) % 101L;
        }
        Core core = new Core();
        for (int it = 0; it < 60; it++) {
            Types.BstSolution solution = core.solve(freq);
            sink += solution.cost();
        }
        long ns = System.nanoTime() - t0;
        System.out.println("optimal_bst_java_d63 ns=" + ns + " sink=" + sink);
    }
}
