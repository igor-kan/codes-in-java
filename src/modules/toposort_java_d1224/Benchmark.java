package com.igorkan.modules.toposort_java_d1224;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        int[] u = {0,0,1,2}; int[] v = {1,2,3,3};
        for (int it = 0; it < 200; ++it) sink += c.topoOrder(4, u, v)[3];
        long ns = System.nanoTime() - t0;
        System.out.println("toposort_java_d1224 ns=" + ns + " sink=" + sink);
    }
}
