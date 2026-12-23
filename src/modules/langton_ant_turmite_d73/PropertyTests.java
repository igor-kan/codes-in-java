package com.igorkan.modules.langton_ant_turmite_d73;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
long seed = 730400L;
for (int trial = 0; trial < 130; trial++) {
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int steps = (int) ((seed >>> 1) % 170L);
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int startRow = (int) ((seed >>> 1) % 21L) - 10;
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int startCol = (int) ((seed >>> 1) % 21L) - 10;
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int startDir = (int) ((seed >>> 1) % 9L) - 4;
    Types.AntResult result = core.simulate(steps, startRow, startCol, startDir);
    if (result.steps() != steps) {
        throw new AssertionError("trial " + trial + " steps mismatch");
    }
    if (result.direction() < 0 || result.direction() > 3) {
        throw new AssertionError("trial " + trial + " direction out of range");
    }
    long[] cells = result.blackCells();
    if (cells.length != result.blackCount()) {
        throw new AssertionError("trial " + trial + " black count mismatch");
    }
    if (result.blackCount() > steps) {
        throw new AssertionError("trial " + trial + " black count exceeds steps");
    }
    if ((result.blackCount() & 1) != (steps & 1)) {
        throw new AssertionError("trial " + trial + " black count parity");
    }
    for (int i = 1; i < cells.length; i++) {
        if (cells[i - 1] >= cells[i]) {
            throw new AssertionError("trial " + trial + " cells not strictly sorted");
        }
    }
    int manhattan = Math.abs(result.row() - startRow) + Math.abs(result.col() - startCol);
    if ((manhattan & 1) != (steps & 1)) {
        throw new AssertionError("trial " + trial + " movement parity");
    }
    Types.AntResult repeated = core.simulate(steps, startRow, startCol, startDir);
    if (!Arrays.equals(repeated.blackCells(), cells)
        || repeated.blackCount() != result.blackCount()
        || repeated.row() != result.row()
        || repeated.col() != result.col()
        || repeated.direction() != result.direction()) {
        throw new AssertionError("trial " + trial + " nondeterministic");
    }
    int probeRow = startRow + (trial % 7) - 3;
    int probeCol = startCol + (trial % 5) - 2;
    long encoded = Core.encodeCell(probeRow, probeCol);
    int foundA = Arrays.binarySearch(cells, encoded);
    Types.AntResult mirrored = core.simulate(steps, startRow, startCol, startDir);
    int foundB = Arrays.binarySearch(mirrored.blackCells(), encoded);
    if ((foundA >= 0) != (foundB >= 0)) {
        throw new AssertionError("trial " + trial + " probe inconsistency");
    }
}
    }
}
