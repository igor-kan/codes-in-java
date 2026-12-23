package com.igorkan.modules.prim_mst_java_d1223;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        int[] u = {0,1,2,0,1}; int[] v = {1,2,3,3,3}; long[] w = {2,3,4,9,5};
        for (int it = 0; it < 200; ++it) sink += c.mstWeight(4, u, v, w);
        long ns = System.nanoTime() - t0;
        System.out.println("prim_mst_java_d1223 ns=" + ns + " sink=" + sink);
    }
}
