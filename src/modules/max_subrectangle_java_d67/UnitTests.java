package com.igorkan.modules.max_subrectangle_java_d67;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.MatrixRect simple = core.bestRectangle(new long[][]{{1L, 2L}, {3L, 4L}});
    if (simple.sum() != 10L) {
        throw new AssertionError("full matrix sum " + simple.sum());
    }
    Types.MatrixRect single = core.bestRectangle(new long[][]{{7L}});
    if (single.sum() != 7L || single.top() != 0 || single.left() != 0
            || single.bottom() != 0 || single.right() != 0) {
        throw new AssertionError("single cell");
    }
    Types.MatrixRect negative = core.bestRectangle(new long[][]{{-5L, -2L}, {-3L, -7L}});
    if (negative.sum() != -2L) {
        throw new AssertionError("negative matrix best " + negative.sum());
    }
    Types.MatrixRect row = core.bestRectangle(new long[][]{{1L, -2L, 3L, 4L, -1L}});
    if (row.sum() != 7L) {
        throw new AssertionError("row best " + row.sum());
    }
    if (core.bestRectangle(new long[0][]).sum() != 0L) {
        throw new AssertionError("empty matrix");
    }
    if (core.bestRectangle(new long[][]{{1L, 2L}, {3L}}).sum() != 0L) {
        throw new AssertionError("ragged matrix");
    }
    long[][] matrix = {{2L, -1L, 3L}, {-4L, 5L, -2L}, {1L, -3L, 4L}};
    Types.MatrixRect best = core.bestRectangle(matrix);
    long total = 0L;
    for (int r = best.top(); r <= best.bottom(); r++) {
        for (int c = best.left(); c <= best.right(); c++) {
            total += matrix[r][c];
        }
    }
    if (total != best.sum()) {
        throw new AssertionError("reported sum " + best.sum() + " actual " + total);
    }
        Invariants.ensure(true, "unit ok");
    }
}
