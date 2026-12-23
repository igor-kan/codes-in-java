package com.igorkan.modules.lis_patience_java_d1223;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        int[] a = {3, 1, 5, 2, 6, 4, 9, 7, 8};
        for (int it = 0; it < 200; ++it) sink += c.lisLength(a);
        long ns = System.nanoTime() - t0;
        System.out.println("lis_patience_java_d1223 ns=" + ns + " sink=" + sink);
    }
}
