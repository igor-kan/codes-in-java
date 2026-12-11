package com.igorkan.modules.spiral_matrix_java_d69;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    long[][] matrix = new long[32][32];
    for (int r = 0; r < matrix.length; r++) {
        for (int c = 0; c < matrix[r].length; c++) {
            matrix[r][c] = r * 32 + c;
        }
    }
    for (int rep = 0; rep < 2000; rep++) {
        sink += core.spiralTraverse(matrix).order().length;
    }
        long ns = System.nanoTime() - t0;
        System.out.println("spiral_matrix_java_d69 ns=" + ns + " sink=" + sink);
    }
}
