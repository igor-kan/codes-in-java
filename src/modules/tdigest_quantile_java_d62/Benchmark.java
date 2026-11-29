package com.igorkan.modules.tdigest_quantile_java_d62;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core d = new Core(64.0);
        for (int i = 0; i < 2000; i++) {
            d.add((i * 37) % 997);
        }
        for (int it = 0; it < 20000; it++) {
            sink += (long) d.quantile(0.5);
        }
        long ns = System.nanoTime() - t0;
        System.out.println("tdigest_quantile_java_d62 ns=" + ns + " sink=" + sink);
    }
}
