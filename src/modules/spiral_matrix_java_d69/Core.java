package com.igorkan.modules.spiral_matrix_java_d69;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.SpiralOrder spiralTraverse(long[][] matrix) {
        int rows = matrix.length;
        if (rows == 0) {
            return new Types.SpiralOrder(0, 0, new long[0]);
        }
        int cols = matrix[0].length;
        for (long[] row : matrix) {
            if (row.length != cols) {
                return new Types.SpiralOrder(rows, 0, new long[0]);
            }
        }
        long[] order = new long[rows * cols];
        int index = 0;
        int top = 0;
        int bottom = rows - 1;
        int left = 0;
        int right = cols - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) {
                order[index++] = matrix[top][c];
            }
            top++;
            for (int r = top; r <= bottom; r++) {
                order[index++] = matrix[r][right];
            }
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    order[index++] = matrix[bottom][c];
                }
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    order[index++] = matrix[r][left];
                }
                left++;
            }
        }
        return new Types.SpiralOrder(rows, cols, order);
    }
}
