package com.igorkan.modules.spiral_matrix_java_d69;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.SpiralOrder square = core.spiralTraverse(new long[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});
    if (square.rows() != 3 || square.cols() != 3
            || !java.util.Arrays.equals(square.order(), new long[]{1, 2, 3, 6, 9, 8, 7, 4, 5})) {
        throw new AssertionError("square spiral");
    }
    Types.SpiralOrder wide = core.spiralTraverse(new long[][]{
        {1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}
    });
    if (!java.util.Arrays.equals(wide.order(), new long[]{1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7})) {
        throw new AssertionError("wide spiral");
    }
    Types.SpiralOrder row = core.spiralTraverse(new long[][]{{4, 5, 6}});
    if (!java.util.Arrays.equals(row.order(), new long[]{4, 5, 6})) {
        throw new AssertionError("single row");
    }
    Types.SpiralOrder column = core.spiralTraverse(new long[][]{{4}, {5}, {6}});
    if (!java.util.Arrays.equals(column.order(), new long[]{4, 5, 6})) {
        throw new AssertionError("single column");
    }
    Types.SpiralOrder empty = core.spiralTraverse(new long[0][]);
    if (empty.rows() != 0 || empty.order().length != 0) {
        throw new AssertionError("empty matrix");
    }
    Types.SpiralOrder ragged = core.spiralTraverse(new long[][]{{1, 2}, {3}});
    if (ragged.rows() != 2 || ragged.cols() != 0 || ragged.order().length != 0) {
        throw new AssertionError("ragged matrix accepted");
    }
        Invariants.ensure(true, "unit ok");
    }
}
