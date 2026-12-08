package com.igorkan.modules.binary_gcd_java_d67;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    long[][] pairs = {{123456789L, 987654321L}, {987654321L, 123456789L}, {1L << 40, 1L << 24}};
    for (int rep = 0; rep < 200; rep++) {
        for (long[] pair : pairs) {
            sink += core.gcd(pair[0], pair[1]);
        }
    }
        long ns = System.nanoTime() - t0;
        System.out.println("binary_gcd_java_d67 ns=" + ns + " sink=" + sink);
    }
}
