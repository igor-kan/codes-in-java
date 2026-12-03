package com.igorkan.modules.splay_tree_java_d65;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        Types.SplaySet set = core.create();
        long[] keys = {5L, 3L, 8L, 1L, 4L, 7L, 9L};
        for (long key : keys) {
            core.insert(set, key);
        }
        core.insert(set, 4L);
        if (core.size(set) != 7) {
            throw new AssertionError("duplicate insert changed size " + core.size(set));
        }
        if (!core.contains(set, 4L) || core.contains(set, 6L)) {
            throw new AssertionError("membership mismatch");
        }
        if (core.kthSmallest(set, 1) != 1L || core.kthSmallest(set, 4) != 5L
                || core.kthSmallest(set, 7) != 9L) {
            throw new AssertionError("rank selection mismatch");
        }
        if (!core.remove(set, 5L)) {
            throw new AssertionError("remove present key failed");
        }
        if (core.contains(set, 5L) || core.size(set) != 6 || core.kthSmallest(set, 4) != 7L) {
            throw new AssertionError("post-remove state mismatch");
        }
        if (core.remove(set, 42L)) {
            throw new AssertionError("removing an absent key must fail");
        }
        Invariants.ensure(true, "unit ok");
    }
}
