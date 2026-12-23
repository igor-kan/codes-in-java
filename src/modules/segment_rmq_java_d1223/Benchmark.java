package com.igorkan.modules.segment_rmq_java_d1223;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        c.init(new long[]{9, 4, 7, 2, 8, 1, 6, 3});
        for (int it = 0; it < 200; ++it) sink += c.queryMin(it & 3, 4 + (it & 3));
        long ns = System.nanoTime() - t0;
        System.out.println("segment_rmq_java_d1223 ns=" + ns + " sink=" + sink);
    }
}
