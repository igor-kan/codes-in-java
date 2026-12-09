package com.igorkan.modules.game_of_life_step_java_d68;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int rows = 40;
    int cols = 40;
    boolean[] cells = new boolean[rows * cols];
    for (int i = 0; i < cells.length; i++) {
        cells[i] = ((i * 1103515245L + 12345L) >>> 3) % 3L == 0L;
    }
    Types.LifeBoard board = new Types.LifeBoard(rows, cols, cells);
    for (int rep = 0; rep < 300; rep++) {
        board = core.step(board);
        for (boolean value : board.cells()) {
            if (value) {
                sink++;
            }
        }
    }
        long ns = System.nanoTime() - t0;
        System.out.println("game_of_life_step_java_d68 ns=" + ns + " sink=" + sink);
    }
}
