package com.igorkan.modules.maximal_square_dp_d70;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int[][] matrix = new int[48][48];
    for (int r = 0; r < matrix.length; r++) {
        for (int c = 0; c < matrix[r].length; c++) {
            if ((r * 31 + c * 17) % 7 != 0) {
                matrix[r][c] = 1;
            }
        }
    }
    for (int rep = 0; rep < 2000; rep++) {
        sink += core.maximalSquare(matrix).area();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("maximal_square_dp_d70 ns=" + ns + " sink=" + sink);
    }
}
