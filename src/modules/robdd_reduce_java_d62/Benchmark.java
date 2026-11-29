package com.igorkan.modules.robdd_reduce_java_d62;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core r = new Core(10);
        int[] x = new int[10];
        for (int i = 0; i < 10; i++) x[i] = r.variable(i);
        int a = r.and(x[1], x[2]);
        int b = r.xor(x[3], a);
        int c = r.or(x[4], x[5]);
        int root = r.xor(x[0], r.or(b, c));
        for (int it = 0; it < 20000; it++) {
            sink += r.satCount(root);
        }
        long ns = System.nanoTime() - t0;
        System.out.println("robdd_reduce_java_d62 ns=" + ns + " sink=" + sink);
    }
}
