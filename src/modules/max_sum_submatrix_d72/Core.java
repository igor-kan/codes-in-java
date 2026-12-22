package com.igorkan.modules.max_sum_submatrix_d72;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.SubmatrixResult maxSubmatrix(int[][] matrix) {
        int rows = matrix.length;
        if (rows == 0) {
            return new Types.SubmatrixResult(0L, -1, -1, -1, -1);
        }
        int cols = matrix[0].length;
        if (cols == 0) {
            return new Types.SubmatrixResult(0L, -1, -1, -1, -1);
        }
        long bestSum = Long.MIN_VALUE;
        int bestTop = -1;
        int bestLeft = -1;
        int bestBottom = -1;
        int bestRight = -1;
        long[] colSums = new long[cols];
        for (int top = 0; top < rows; top++) {
            Arrays.fill(colSums, 0L);
            for (int bottom = top; bottom < rows; bottom++) {
                int[] row = matrix[bottom];
                for (int c = 0; c < cols; c++) {
                    colSums[c] += (long) row[c];
                }
                long current = 0L;
                int currentStart = 0;
                for (int c = 0; c < cols; c++) {
                    if (current <= 0L) {
                        current = colSums[c];
                        currentStart = c;
                    } else {
                        current += colSums[c];
                    }
                    if (current > bestSum) {
                        bestSum = current;
                        bestTop = top;
                        bestLeft = currentStart;
                        bestBottom = bottom;
                        bestRight = c;
                    }
                }
            }
        }
        return new Types.SubmatrixResult(bestSum, bestTop, bestLeft, bestBottom, bestRight);
    }
}
