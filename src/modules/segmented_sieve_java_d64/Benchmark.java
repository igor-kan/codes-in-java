package com.igorkan.modules.segmented_sieve_java_d64;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
        for (int it = 0; it < 200; it++) {
            sink += core.primesInRange(1000 + it, 3000 + it).count();
        }
        long ns = System.nanoTime() - t0;
        System.out.println("segmented_sieve_java_d64 ns=" + ns + " sink=" + sink);
    }
}
