package com.igorkan.modules.matrix_chain_order_java_d64;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        long[] dimensions = new long[32];
        for (int i = 0; i < dimensions.length; i++) {
            dimensions[i] = 5L + (i % 9);
        }
        Core core = new Core();
        for (int it = 0; it < 400; it++) {
            sink += core.solve(dimensions).cost();
        }
        long ns = System.nanoTime() - t0;
        System.out.println("matrix_chain_order_java_d64 ns=" + ns + " sink=" + sink);
    }
}
