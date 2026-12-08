package com.igorkan.modules.grundy_subtraction_java_d67;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.GrundyTable table = core.solve(8, new int[]{1, 2});
    int[] want = {0, 1, 2, 0, 1, 2, 0, 1, 2};
    for (int i = 0; i < want.length; i++) {
        if (table.values()[i] != want[i]) {
            throw new AssertionError("grundy " + i + " = " + table.values()[i]);
        }
        if (table.wins()[i] != (want[i] != 0)) {
            throw new AssertionError("win flag " + i);
        }
    }
    Types.GrundyTable single = core.solve(5, new int[]{1});
    for (int pile = 0; pile <= 5; pile++) {
        if (single.values()[pile] != pile % 2) {
            throw new AssertionError("single move grundy " + pile);
        }
    }
    Types.GrundyTable odd = core.solve(6, new int[]{1, 3});
    int[] oddWant = {0, 1, 0, 1, 0, 1, 0};
    for (int i = 0; i < oddWant.length; i++) {
        if (odd.values()[i] != oddWant[i]) {
            throw new AssertionError("odd grundy " + i);
        }
    }
    Types.GrundyTable ignored = core.solve(4, new int[]{0, -3, 2});
    if (ignored.values()[1] != 0 || ignored.values()[2] != 1) {
        throw new AssertionError("ignored moves table");
    }
    Types.GrundyTable empty = core.solve(-1, new int[]{1});
    if (empty.values().length != 0 || empty.wins().length != 0) {
        throw new AssertionError("negative pile table");
    }
        Invariants.ensure(true, "unit ok");
    }
}
