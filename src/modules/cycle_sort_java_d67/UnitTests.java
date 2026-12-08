package com.igorkan.modules.cycle_sort_java_d67;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    long[] values = {5L, 3L, 1L, 4L, 2L};
    Types.SortStats stats = core.sort(values);
    for (int i = 0; i < values.length; i++) {
        if (values[i] != i + 1L) {
            throw new AssertionError("sorted value " + i + " = " + values[i]);
        }
    }
    if (stats.writes() == 0) {
        throw new AssertionError("unsorted input produced zero writes");
    }
    long[] duplicates = {3L, 1L, 3L, 2L, 1L};
    core.sort(duplicates);
    long[] want = {1L, 1L, 2L, 3L, 3L};
    for (int i = 0; i < duplicates.length; i++) {
        if (duplicates[i] != want[i]) {
            throw new AssertionError("duplicate sort " + i);
        }
    }
    long[] sorted = {1L, 2L, 3L, 4L};
    if (core.sort(sorted).writes() != 0) {
        throw new AssertionError("sorted input writes");
    }
    long[] empty = new long[0];
    Types.SortStats emptyStats = core.sort(empty);
    if (emptyStats.writes() != 0 || emptyStats.cycles() != 0) {
        throw new AssertionError("empty stats");
    }
        Invariants.ensure(true, "unit ok");
    }
}
