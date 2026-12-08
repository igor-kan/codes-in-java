package com.igorkan.modules.grundy_subtraction_java_d67;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int limit = 400;
    int[] moves = {1, 2, 3, 5, 8};
    for (int rep = 0; rep < 200; rep++) {
        sink += core.solve(limit, moves).values()[limit];
    }
        long ns = System.nanoTime() - t0;
        System.out.println("grundy_subtraction_java_d67 ns=" + ns + " sink=" + sink);
    }
}
