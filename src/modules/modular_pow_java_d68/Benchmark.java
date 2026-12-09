package com.igorkan.modules.modular_pow_java_d68;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    long[][] cases = {{2L, 1000L, 1000000007L}, {3L, 500L, 999999937L}, {5L, 800L, 1000000009L}};
    for (int rep = 0; rep < 5000; rep++) {
        for (long[] c : cases) {
            sink += core.pow(c[0], c[1], c[2]).value();
        }
    }
        long ns = System.nanoTime() - t0;
        System.out.println("modular_pow_java_d68 ns=" + ns + " sink=" + sink);
    }
}
