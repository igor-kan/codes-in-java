package com.igorkan.modules.dijkstra_java_d1224;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        int[] u = {0,0,2,1}; int[] v = {1,2,1,3}; long[] w = {4,1,2,1};
        for (int it = 0; it < 200; ++it) sink += c.shortest(4, 0, u, v, w)[3];
        long ns = System.nanoTime() - t0;
        System.out.println("dijkstra_java_d1224 ns=" + ns + " sink=" + sink);
    }
}
