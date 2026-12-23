package com.igorkan.modules.langton_ant_turmite_d73;

import java.util.*;

public final class Core implements Contract {
    public static long encodeCell(int row, int col) {
    return ((long) row << 32) | (col & 0xffffffffL);
}

@Override
public Types.AntResult simulate(int steps, int startRow, int startCol, int startDir) {
    int totalSteps = Math.max(0, steps);
    int direction = ((startDir % 4) + 4) % 4;
    int[] deltaRow = {-1, 0, 1, 0};
    int[] deltaCol = {0, 1, 0, -1};
    int row = startRow;
    int col = startCol;
    Set<Long> black = new HashSet<>();
    for (int step = 0; step < totalSteps; step++) {
        long key = encodeCell(row, col);
        if (black.contains(key)) {
            direction = (direction + 3) % 4;
            black.remove(key);
        } else {
            direction = (direction + 1) % 4;
            black.add(key);
        }
        row += deltaRow[direction];
        col += deltaCol[direction];
    }
    long[] cells = new long[black.size()];
    int index = 0;
    for (long cell : black) {
        cells[index] = cell;
        index++;
    }
    Arrays.sort(cells);
    return new Types.AntResult(cells, cells.length, totalSteps, row, col, direction);
}
}
