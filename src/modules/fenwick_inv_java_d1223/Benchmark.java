package com.igorkan.modules.fenwick_inv_java_d1223;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        int[] a = {8, 3, 7, 1, 6, 2, 5, 4};
        for (int it = 0; it < 200; ++it) sink += c.inversions(a);
        long ns = System.nanoTime() - t0;
        System.out.println("fenwick_inv_java_d1223 ns=" + ns + " sink=" + sink);
    }
}
