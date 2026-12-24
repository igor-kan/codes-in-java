package com.igorkan.modules.kosaraju_scc_java_d1224;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        int[] u = {0,1,2,2,3,4}; int[] v = {1,2,0,3,4,3};
        for (int it = 0; it < 200; ++it) sink += c.sccCount(5, u, v);
        long ns = System.nanoTime() - t0;
        System.out.println("kosaraju_scc_java_d1224 ns=" + ns + " sink=" + sink);
    }
}
