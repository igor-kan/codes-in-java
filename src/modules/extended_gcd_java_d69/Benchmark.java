package com.igorkan.modules.extended_gcd_java_d69;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    long[][] pairs = {{123456L, 7890L}, {987654L, -3210L}, {111111L, 222222L}};
    for (int rep = 0; rep < 5000; rep++) {
        for (long[] pair : pairs) {
            sink += core.extendedGCD(pair[0], pair[1]).gcd();
        }
    }
        long ns = System.nanoTime() - t0;
        System.out.println("extended_gcd_java_d69 ns=" + ns + " sink=" + sink);
    }
}
