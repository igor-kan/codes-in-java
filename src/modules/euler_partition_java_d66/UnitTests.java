package com.igorkan.modules.euler_partition_java_d66;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    long[] known = {1L, 1L, 2L, 3L, 5L, 7L, 11L, 15L, 22L, 30L, 42L};
    for (int n = 0; n < known.length; n++) {
        if (core.count(n) != known[n]) {
            throw new AssertionError("p(" + n + ") = " + core.count(n));
        }
    }
    long[] distinct = {1L, 1L, 1L, 2L, 2L, 3L, 4L, 5L, 6L, 8L, 10L};
    for (int n = 0; n < distinct.length; n++) {
        if (core.distinctCount(n) != distinct[n]) {
            throw new AssertionError("q(" + n + ") = " + core.distinctCount(n));
        }
    }
    Types.PartitionTable table = core.table(10);
    if (table.values().length != 11 || table.values()[10] != 42L) {
        throw new AssertionError("partition table");
    }
    if (core.table(-1).values().length != 0) {
        throw new AssertionError("negative table");
    }
    if (core.count(-3) != 0L || core.distinctCount(-3) != 0L) {
        throw new AssertionError("negative count");
    }
        Invariants.ensure(true, "unit ok");
    }
}
