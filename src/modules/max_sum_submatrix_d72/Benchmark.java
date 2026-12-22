package com.igorkan.modules.max_sum_submatrix_d72;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int[][] matrix = new int[8][8];
    for (int r = 0; r < 8; r++) {
        for (int c = 0; c < 8; c++) {
            matrix[r][c] = ((r * 13 + c * 7) % 19) - 9;
        }
    }
    for (int rep = 0; rep < 1500; rep++) {
        sink += core.maxSubmatrix(matrix).maxSum();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("max_sum_submatrix_d72 ns=" + ns + " sink=" + sink);
    }
}
