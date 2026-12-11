package com.igorkan.modules.max_product_subarray_java_d69;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    long[] values = new long[256];
    for (int i = 0; i < values.length; i++) {
        values[i] = ((i * 7 + 3) % 5) - 2L;
    }
    for (int rep = 0; rep < 2000; rep++) {
        sink += core.maxProduct(values);
    }
        long ns = System.nanoTime() - t0;
        System.out.println("max_product_subarray_java_d69 ns=" + ns + " sink=" + sink);
    }
}
