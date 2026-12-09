package com.igorkan.modules.game_of_life_step_java_d68;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.LifeBoard step(Types.LifeBoard board) {
        if (board == null || board.rows() <= 0 || board.cols() <= 0) {
            return new Types.LifeBoard(0, 0, new boolean[0]);
        }
        int rows = board.rows();
        int cols = board.cols();
        boolean[] src = board.cells();
        boolean[] dst = new boolean[rows * cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int live = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) {
                            continue;
                        }
                        int nr = r + dr;
                        int nc = c + dc;
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && src[nr * cols + nc]) {
                            live++;
                        }
                    }
                }
                boolean alive = src[r * cols + c];
                dst[r * cols + c] = alive ? (live == 2 || live == 3) : (live == 3);
            }
        }
        return new Types.LifeBoard(rows, cols, dst);
    }
}
