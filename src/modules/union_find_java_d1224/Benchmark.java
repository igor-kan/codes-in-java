package com.igorkan.modules.union_find_java_d1224;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core d = new Core(); d.init(16);
        for (int it = 0; it < 200; ++it) { d.union(it & 15, (it + 1) & 15); sink += d.components(); }
        long ns = System.nanoTime() - t0;
        System.out.println("union_find_java_d1224 ns=" + ns + " sink=" + sink);
    }
}
