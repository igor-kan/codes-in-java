package com.igorkan.modules.spiral_matrix_java_d69;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 690500L;
    for (int trial = 0; trial < 150; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int rows = (int) ((seed >>> 1) % 6L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int cols = (int) ((seed >>> 1) % 6L);
        long[][] matrix = new long[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                matrix[r][c] = r * cols + c;
            }
        }
        Types.SpiralOrder result = core.spiralTraverse(matrix);
        int wantCols = rows == 0 ? 0 : cols;
        if (result.rows() != rows || result.cols() != wantCols) {
            throw new AssertionError("trial " + trial + " shape");
        }
        if (result.order().length != rows * cols) {
            throw new AssertionError("trial " + trial + " length");
        }
        boolean[] seen = new boolean[rows * cols];
        for (long value : result.order()) {
            int slot = (int) value;
            if (slot < 0 || slot >= rows * cols || seen[slot]) {
                throw new AssertionError("trial " + trial + " duplicate or range");
            }
            seen[slot] = true;
        }
        for (boolean flag : seen) {
            if (!flag) {
                throw new AssertionError("trial " + trial + " missing cell");
            }
        }
    }
    }
}
