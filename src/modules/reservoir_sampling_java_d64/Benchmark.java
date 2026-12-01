package com.igorkan.modules.reservoir_sampling_java_d64;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
        for (int it = 0; it < 600; it++) {
            sink += core.sample(1000, 16, it).reservoirSize();
        }
        long ns = System.nanoTime() - t0;
        System.out.println("reservoir_sampling_java_d64 ns=" + ns + " sink=" + sink);
    }
}
