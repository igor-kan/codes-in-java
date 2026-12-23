package com.igorkan.modules.heap_sort_siftdown_d73;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
long[] values = new long[64];
for (int i = 0; i < values.length; i++) {
    values[i] = ((i * 37L + 11L) % 101L) - 50L;
}
for (int rep = 0; rep < 1500; rep++) {
    sink += core.sort(values).swaps();
}
        long ns = System.nanoTime() - t0;
        System.out.println("heap_sort_siftdown_d73 ns=" + ns + " sink=" + sink);
    }
}
