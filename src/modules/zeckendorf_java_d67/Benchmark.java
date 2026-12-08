package com.igorkan.modules.zeckendorf_java_d67;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    long[] queries = {1000L, 123456L, 987654321L};
    for (int rep = 0; rep < 200; rep++) {
        for (long q : queries) {
            sink += core.represent(q).total();
        }
    }
        long ns = System.nanoTime() - t0;
        System.out.println("zeckendorf_java_d67 ns=" + ns + " sink=" + sink);
    }
}
