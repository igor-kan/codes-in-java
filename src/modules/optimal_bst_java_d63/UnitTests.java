package com.igorkan.modules.optimal_bst_java_d63;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        Types.BstSolution first = core.solve(new long[] {34L, 8L, 50L});
        if (first.cost() != 142L || first.root() != 3) {
            throw new AssertionError("expected cost 142 root 3, got " + first);
        }
        Types.BstSolution balanced = core.solve(new long[] {1L, 1L, 1L});
        if (balanced.cost() != 5L || balanced.root() != 2) {
            throw new AssertionError("balanced tree cost");
        }
        Types.BstSolution empty = core.solve(new long[0]);
        if (empty.cost() != 0L || empty.root() != 0) {
            throw new AssertionError("empty tree");
        }
        Types.BstSolution single = core.solve(new long[] {7L});
        if (single.cost() != 7L || single.root() != 1) {
            throw new AssertionError("single key");
        }
        boolean threw = false;
        try {
            core.solve(new long[] {-1L});
        } catch (Errors.ModuleException expected) {
            threw = true;
        }
        if (!threw) {
            throw new AssertionError("negative frequency must fail");
        }
        Invariants.ensure(true, "unit ok");
    }
}
