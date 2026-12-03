package com.igorkan.modules.sqrt_decomposition_java_d65;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
        int[] data = new int[4096];
        for (int i = 0; i < data.length; i++) {
            data[i] = i % 97;
        }
        Types.SqrtArray array = core.build(data);
        long acc = 0L;
        for (int rep = 0; rep < 300; rep++) {
            int left = rep % data.length;
            int right = Math.min(data.length - 1, left + 100);
            core.rangeAdd(array, left, right, 1L);
            acc ^= core.rangeSum(array, 0, data.length - 1);
        }
        sink += acc;
        long ns = System.nanoTime() - t0;
        System.out.println("sqrt_decomposition_java_d65 ns=" + ns + " sink=" + sink);
    }
}
