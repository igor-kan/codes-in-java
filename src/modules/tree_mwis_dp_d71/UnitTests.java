package com.igorkan.modules.tree_mwis_dp_d71;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.MwisResult empty = core.maxWeightIndependentSet(new long[0], new int[0][]);
    if (empty.weight() != 0L || empty.chosen().length != 0) {
        throw new AssertionError("empty tree " + empty);
    }
    Types.MwisResult single = core.maxWeightIndependentSet(new long[]{5L}, new int[0][]);
    if (single.weight() != 5L || single.chosen().length != 1 || !single.chosen()[0]) {
        throw new AssertionError("single vertex " + single);
    }
    Types.MwisResult path = core.maxWeightIndependentSet(
        new long[]{1L, 2L, 3L, 4L},
        new int[][]{{0, 1}, {1, 2}, {2, 3}}
    );
    if (path.weight() != 6L) {
        throw new AssertionError("path weight " + path.weight());
    }
    if (path.chosen()[0] || !path.chosen()[1] || path.chosen()[2] || !path.chosen()[3]) {
        throw new AssertionError("path chosen " + Arrays.toString(path.chosen()));
    }
    Types.MwisResult star = core.maxWeightIndependentSet(
        new long[]{10L, 6L, 6L, 6L},
        new int[][]{{0, 1}, {0, 2}, {0, 3}}
    );
    if (star.weight() != 18L || star.chosen()[0]) {
        throw new AssertionError("star " + star);
    }
    Types.MwisResult pair = core.maxWeightIndependentSet(
        new long[]{3L, 2L, 3L},
        new int[][]{{0, 1}, {1, 2}}
    );
    if (pair.weight() != 6L || !pair.chosen()[0] || pair.chosen()[1] || !pair.chosen()[2]) {
        throw new AssertionError("endpoints " + pair);
    }
    Types.MwisResult negative = core.maxWeightIndependentSet(
        new long[]{-1L, -2L, -3L},
        new int[][]{{0, 1}, {1, 2}}
    );
    if (negative.weight() != 0L) {
        throw new AssertionError("negative tree " + negative);
    }
    for (boolean flag : negative.chosen()) {
        if (flag) {
            throw new AssertionError("negative tree selected a vertex");
        }
    }
    Types.MwisResult forest = core.maxWeightIndependentSet(new long[]{1L, 2L, 3L}, new int[0][]);
    if (forest.weight() != 6L) {
        throw new AssertionError("edgeless forest " + forest);
    }
        Invariants.ensure(true, "unit ok");
    }
}
