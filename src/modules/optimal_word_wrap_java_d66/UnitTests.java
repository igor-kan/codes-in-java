package com.igorkan.modules.optimal_word_wrap_java_d66;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.WrapResult result = core.wrap(new long[]{3L, 2L, 2L, 5L}, 6L);
    if (result.cost() != 10L) {
        throw new AssertionError("cost " + result.cost());
    }
    int[] breaks = result.breaks();
    if (breaks.length != 3 || breaks[0] != 0 || breaks[1] != 1 || breaks[2] != 3) {
        throw new AssertionError("breaks");
    }
    Types.WrapResult single = core.wrap(new long[]{4L}, 10L);
    if (single.cost() != 0L || single.breaks().length != 1 || single.breaks()[0] != 0) {
        throw new AssertionError("single word");
    }
    if (core.wrap(new long[]{2L, 2L}, 5L).cost() != 0L) {
        throw new AssertionError("exact fit");
    }
    if (core.wrap(new long[]{1L, 1L, 1L, 1L}, 3L).cost() != 0L) {
        throw new AssertionError("four words");
    }
    if (core.wrap(new long[]{5L, 1L}, 4L).cost() != -1L) {
        throw new AssertionError("oversized word");
    }
    Types.WrapResult empty = core.wrap(new long[0], 5L);
    if (empty.cost() != 0L || empty.breaks().length != 0) {
        throw new AssertionError("empty input");
    }
        Invariants.ensure(true, "unit ok");
    }
}
