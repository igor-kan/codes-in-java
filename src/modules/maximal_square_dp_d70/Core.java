package com.igorkan.modules.maximal_square_dp_d70;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.SquareInfo maximalSquare(int[][] matrix) {
        int rows = matrix.length;
        if (rows == 0) {
            return new Types.SquareInfo(0, 0);
        }
        int cols = matrix[0].length;
        for (int[] row : matrix) {
            if (row.length != cols) {
                return new Types.SquareInfo(0, 0);
            }
        }
        if (cols == 0) {
            return new Types.SquareInfo(0, 0);
        }
        int[] dp = new int[cols + 1];
        int best = 0;
        for (int r = 0; r < rows; r++) {
            int prevDiag = 0;
            for (int c = 0; c < cols; c++) {
                int above = dp[c + 1];
                if (matrix[r][c] == 1) {
                    int value = above;
                    if (dp[c] < value) {
                        value = dp[c];
                    }
                    if (prevDiag < value) {
                        value = prevDiag;
                    }
                    dp[c + 1] = value + 1;
                    if (dp[c + 1] > best) {
                        best = dp[c + 1];
                    }
                } else {
                    dp[c + 1] = 0;
                }
                prevDiag = above;
            }
        }
        return new Types.SquareInfo(best, best * best);
    }
}
