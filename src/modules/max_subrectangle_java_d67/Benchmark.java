package com.igorkan.modules.max_subrectangle_java_d67;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    long[][] matrix = new long[40][40];
    for (int r = 0; r < 40; r++) {
        for (int c = 0; c < 40; c++) {
            matrix[r][c] = (r * 17L + c * 31L) % 41L - 20L;
        }
    }
    for (int rep = 0; rep < 200; rep++) {
        sink += core.bestRectangle(matrix).sum();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("max_subrectangle_java_d67 ns=" + ns + " sink=" + sink);
    }
}
