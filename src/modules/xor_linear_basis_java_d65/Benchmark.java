package com.igorkan.modules.xor_linear_basis_java_d65;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
        long[] values = new long[512];
        for (int i = 0; i < values.length; i++) {
            values[i] = ((long) i * 2654435761L) ^ ((long) i << 21);
        }
        long acc = 0L;
        for (int rep = 0; rep < 200; rep++) {
            acc ^= core.maxSubsetXor(values);
        }
        sink += acc;
        long ns = System.nanoTime() - t0;
        System.out.println("xor_linear_basis_java_d65 ns=" + ns + " sink=" + sink);
    }
}
