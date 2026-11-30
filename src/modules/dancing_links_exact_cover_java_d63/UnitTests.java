package com.igorkan.modules.dancing_links_exact_cover_java_d63;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core solver = new Core();
        int[] simple = solver.solve(3, new int[][] {{0}, {1}, {2}});
        if (!java.util.Arrays.equals(simple, new int[] {0, 1, 2})) {
            throw new AssertionError("simple cover " + java.util.Arrays.toString(simple));
        }
        int[][] overlapping = {{0, 1}, {1, 2}, {2, 3}, {0, 3}};
        int[] chosenRows = solver.solve(4, overlapping);
        if (chosenRows == null || chosenRows.length != 2) {
            throw new AssertionError("expected two overlapping rows");
        }
        boolean[] covered = new boolean[4];
        for (int row : chosenRows) {
            for (int column : overlapping[row]) {
                if (covered[column]) {
                    throw new AssertionError("column covered twice");
                }
                covered[column] = true;
            }
        }
        for (boolean flag : covered) {
            if (!flag) {
                throw new AssertionError("column left uncovered");
            }
        }
        if (solver.solve(2, new int[][] {{0}, {0}}) != null) {
            throw new AssertionError("unsatisfiable instance returned rows");
        }
        boolean threw = false;
        try {
            solver.solve(2, new int[][] {{0, 0}});
        } catch (Errors.ModuleException expected) {
            threw = true;
        }
        if (!threw) {
            throw new AssertionError("duplicate row member must fail");
        }
        Invariants.ensure(true, "unit ok");
    }
}
