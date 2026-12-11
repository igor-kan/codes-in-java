package com.igorkan.modules.next_permutation_java_d69;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    long[] values = new long[8];
    for (int i = 0; i < values.length; i++) {
        values[i] = (i * 5) % 8;
    }
    for (int rep = 0; rep < 2000; rep++) {
        sink += core.next(values).values()[0];
    }
        long ns = System.nanoTime() - t0;
        System.out.println("next_permutation_java_d69 ns=" + ns + " sink=" + sink);
    }
}
