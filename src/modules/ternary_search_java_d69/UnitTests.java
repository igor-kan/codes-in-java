package com.igorkan.modules.ternary_search_java_d69;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.PeakResult middle = core.ternarySearchMax(new long[]{1, 2, 3, 2, 1});
    if (middle.index() != 2 || middle.value() != 3L) {
        throw new AssertionError("middle peak " + middle.index());
    }
    Types.PeakResult ascending = core.ternarySearchMax(new long[]{1, 2, 3, 4});
    if (ascending.index() != 3 || ascending.value() != 4L) {
        throw new AssertionError("ascending peak");
    }
    Types.PeakResult descending = core.ternarySearchMax(new long[]{9, 8, 7});
    if (descending.index() != 0 || descending.value() != 9L) {
        throw new AssertionError("descending peak");
    }
    Types.PeakResult single = core.ternarySearchMax(new long[]{42});
    if (single.index() != 0 || single.value() != 42L) {
        throw new AssertionError("single peak");
    }
    Types.PeakResult empty = core.ternarySearchMax(new long[0]);
    if (empty.index() != -1 || empty.value() != 0L) {
        throw new AssertionError("empty peak");
    }
        Invariants.ensure(true, "unit ok");
    }
}
