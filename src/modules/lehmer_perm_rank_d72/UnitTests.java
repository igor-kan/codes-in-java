package com.igorkan.modules.lehmer_perm_rank_d72;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    if (core.rankOf(new int[]{1, 2, 3, 4}) != 0L) {
        throw new AssertionError("identity rank");
    }
    if (core.rankOf(new int[]{4, 3, 2, 1}) != 23L) {
        throw new AssertionError("reverse rank");
    }
    if (core.rankOf(new int[]{2, 1, 3, 4}) != 6L) {
        throw new AssertionError("swap rank");
    }
    Types.PermCode first = core.unrank(4, 0L);
    if (!Arrays.equals(first.permutation(), new int[]{1, 2, 3, 4}) || first.rank() != 0L) {
        throw new AssertionError("unrank zero " + Arrays.toString(first.permutation()));
    }
    Types.PermCode last = core.unrank(4, 23L);
    if (!Arrays.equals(last.permutation(), new int[]{4, 3, 2, 1}) || last.rank() != 23L) {
        throw new AssertionError("unrank last " + Arrays.toString(last.permutation()));
    }
    Types.PermCode middle = core.unrank(4, 6L);
    if (!Arrays.equals(middle.permutation(), new int[]{2, 1, 3, 4})) {
        throw new AssertionError("unrank six " + Arrays.toString(middle.permutation()));
    }
    Types.PermCode empty = core.unrank(0, 0L);
    if (empty.permutation().length != 0 || empty.rank() != 0L) {
        throw new AssertionError("unrank empty");
    }
    if (core.rankOf(new int[0]) != 0L) {
        throw new AssertionError("rank empty");
    }
    Types.PermCode single = core.unrank(1, 0L);
    if (!Arrays.equals(single.permutation(), new int[]{1})) {
        throw new AssertionError("unrank single");
    }
        Invariants.ensure(true, "unit ok");
    }
}
