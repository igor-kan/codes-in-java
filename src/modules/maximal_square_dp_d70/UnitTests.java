package com.igorkan.modules.maximal_square_dp_d70;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    int[][] sample = {
        {1, 0, 1, 0, 0},
        {1, 0, 1, 1, 1},
        {1, 1, 1, 1, 1},
        {1, 0, 0, 1, 0},
    };
    Types.SquareInfo got = core.maximalSquare(sample);
    if (got.side() != 2 || got.area() != 4) {
        throw new AssertionError("sample " + got);
    }
    Types.SquareInfo full = core.maximalSquare(new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}});
    if (full.side() != 3 || full.area() != 9) {
        throw new AssertionError("full square");
    }
    if (core.maximalSquare(new int[][]{{0, 0}, {0, 0}}).area() != 0) {
        throw new AssertionError("zero grid");
    }
    if (core.maximalSquare(new int[][]{{1}}).side() != 1) {
        throw new AssertionError("single cell");
    }
    if (core.maximalSquare(new int[0][]).side() != 0) {
        throw new AssertionError("empty grid");
    }
    if (core.maximalSquare(new int[][]{{1, 1}, {1}}).side() != 0) {
        throw new AssertionError("ragged grid");
    }
        Invariants.ensure(true, "unit ok");
    }
}
