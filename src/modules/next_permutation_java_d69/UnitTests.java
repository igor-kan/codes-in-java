package com.igorkan.modules.next_permutation_java_d69;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.PermutationStep ascending = core.next(new long[]{1, 2, 3});
    if (!ascending.changed() || !java.util.Arrays.equals(ascending.values(), new long[]{1, 3, 2})) {
        throw new AssertionError("ascending step");
    }
    Types.PermutationStep descending = core.next(new long[]{3, 2, 1});
    if (descending.changed() || !java.util.Arrays.equals(descending.values(), new long[]{3, 2, 1})) {
        throw new AssertionError("descending step");
    }
    Types.PermutationStep duplicated = core.next(new long[]{1, 1, 5});
    if (!duplicated.changed() || !java.util.Arrays.equals(duplicated.values(), new long[]{1, 5, 1})) {
        throw new AssertionError("duplicate step");
    }
    Types.PermutationStep pivot = core.next(new long[]{1, 3, 2});
    if (!pivot.changed() || !java.util.Arrays.equals(pivot.values(), new long[]{2, 1, 3})) {
        throw new AssertionError("pivot step");
    }
    Types.PermutationStep single = core.next(new long[]{7});
    if (single.changed() || single.values().length != 1) {
        throw new AssertionError("single step");
    }
    Types.PermutationStep empty = core.next(new long[0]);
    if (empty.changed() || empty.values().length != 0) {
        throw new AssertionError("empty step");
    }
        Invariants.ensure(true, "unit ok");
    }
}
