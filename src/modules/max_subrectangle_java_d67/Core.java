package com.igorkan.modules.max_subrectangle_java_d67;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.MatrixRect bestRectangle(long[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new Types.MatrixRect(0, 0, 0, 0, 0L);
        }
        int rows = matrix.length;
        int cols = matrix[0].length;
        for (long[] row : matrix) {
            if (row == null || row.length != cols) {
                return new Types.MatrixRect(0, 0, 0, 0, 0L);
            }
        }
        long best = Long.MIN_VALUE / 4L;
        Types.MatrixRect rect = new Types.MatrixRect(0, 0, 0, 0, 0L);
        for (int top = 0; top < rows; top++) {
            long[] band = new long[cols];
            for (int bottom = top; bottom < rows; bottom++) {
                for (int c = 0; c < cols; c++) {
                    band[c] += matrix[bottom][c];
                }
                long curSum = 0L;
                int curLeft = 0;
                for (int c = 0; c < cols; c++) {
                    if (curSum <= 0L) {
                        curSum = band[c];
                        curLeft = c;
                    } else {
                        curSum += band[c];
                    }
                    if (curSum > best) {
                        best = curSum;
                        rect = new Types.MatrixRect(top, curLeft, bottom, c, curSum);
                    }
                }
            }
        }
        return rect;
    }
}
