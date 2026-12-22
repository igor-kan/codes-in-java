package com.igorkan.modules.max_sum_submatrix_d72;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.SubmatrixResult mixed = core.maxSubmatrix(new int[][]{
        {1, 2, -1},
        {-2, 3, 4},
    });
    if (mixed.maxSum() != 8L || mixed.top() != 0 || mixed.left() != 1
            || mixed.bottom() != 1 || mixed.right() != 2) {
        throw new AssertionError("mixed submatrix " + mixed);
    }
    Types.SubmatrixResult negative = core.maxSubmatrix(new int[][]{
        {-5, -2},
        {-3, -4},
    });
    if (negative.maxSum() != -2L || negative.top() != 0 || negative.left() != 1) {
        throw new AssertionError("negative submatrix " + negative);
    }
    Types.SubmatrixResult single = core.maxSubmatrix(new int[][]{{7}});
    if (single.maxSum() != 7L || single.top() != 0 || single.left() != 0
            || single.bottom() != 0 || single.right() != 0) {
        throw new AssertionError("single submatrix " + single);
    }
    Types.SubmatrixResult emptyRows = core.maxSubmatrix(new int[0][]);
    if (emptyRows.maxSum() != 0L || emptyRows.top() != -1) {
        throw new AssertionError("empty rows " + emptyRows);
    }
    Types.SubmatrixResult emptyCols = core.maxSubmatrix(new int[][]{new int[0], new int[0]});
    if (emptyCols.maxSum() != 0L || emptyCols.left() != -1) {
        throw new AssertionError("empty cols " + emptyCols);
    }
    Types.SubmatrixResult row = core.maxSubmatrix(new int[][]{{-2, 5, -1, 4, -3}});
    if (row.maxSum() != 8L || row.left() != 1 || row.right() != 3) {
        throw new AssertionError("row submatrix " + row);
    }
        Invariants.ensure(true, "unit ok");
    }
}
