package com.igorkan.modules.xor_linear_basis_java_d65;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        if (core.maxSubsetXor(new long[] {1L, 2L, 3L}) != 3L) {
            throw new AssertionError("expected maximum 3 for 1,2,3");
        }
        if (core.basisRank(new long[] {1L, 2L, 3L, 3L}) != 2) {
            throw new AssertionError("expected rank 2 for 1,2,3,3");
        }
        Types.BasisView view = core.summarize(new long[] {5L, 6L});
        if (view.rank() != 2 || view.maxXor() != 6L) {
            throw new AssertionError("unexpected view " + view);
        }
        if (core.maxSubsetXor(new long[] {0L, 0L}) != 0L) {
            throw new AssertionError("zero vectors must maximize to zero");
        }
        if (core.basisRank(new long[] {7L, 7L}) != 1) {
            throw new AssertionError("duplicate vectors must not increase rank");
        }
        Invariants.ensure(true, "unit ok");
    }
}
