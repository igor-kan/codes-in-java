package com.igorkan.modules.maximal_square_dp_d70;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    final class Brute {
        int best(int[][] matrix) {
            int rows = matrix.length;
            if (rows == 0) {
                return 0;
            }
            int cols = matrix[0].length;
            int bestSide = 0;
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    for (int k = 1; r + k <= rows && c + k <= cols; k++) {
                        boolean ok = true;
                        for (int i = r; i < r + k && ok; i++) {
                            for (int j = c; j < c + k; j++) {
                                if (matrix[i][j] != 1) {
                                    ok = false;
                                    break;
                                }
                            }
                        }
                        if (!ok) {
                            break;
                        }
                        if (k > bestSide) {
                            bestSide = k;
                        }
                    }
                }
            }
            return bestSide;
        }
    }
    Brute brute = new Brute();
    long seed = 700200L;
    for (int trial = 0; trial < 150; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int rows = (int) ((seed >>> 1) % 6L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int cols = (int) ((seed >>> 1) % 6L);
        int[][] matrix = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                matrix[r][c] = (int) ((seed >>> 1) % 2L);
            }
        }
        Types.SquareInfo got = core.maximalSquare(matrix);
        int want = brute.best(matrix);
        if (got.side() != want) {
            throw new AssertionError("trial " + trial + " side " + got.side() + " want " + want);
        }
        if (got.area() != want * want) {
            throw new AssertionError("trial " + trial + " area");
        }
        if (got.side() > Math.min(rows, cols)) {
            throw new AssertionError("trial " + trial + " dimension bound");
        }
    }
    }
}
