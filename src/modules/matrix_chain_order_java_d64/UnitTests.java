package com.igorkan.modules.matrix_chain_order_java_d64;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        Types.ChainResult result = core.solve(new long[] {10L, 30L, 5L, 60L});
        if (result.cost() != 4500L || result.root() != 1) {
            throw new AssertionError("expected 4500 root 1, got " + result);
        }
        Types.ChainResult classic = core.solve(new long[] {40L, 20L, 30L, 10L, 30L});
        if (classic.cost() != 26000L) {
            throw new AssertionError("classic cost " + classic.cost());
        }
        if (core.solve(new long[] {5L, 7L}).cost() != 0L) {
            throw new AssertionError("single matrix must cost zero");
        }
        if (core.solve(new long[] {9L}).cost() != 0L) {
            throw new AssertionError("empty chain must cost zero");
        }
        boolean threw = false;
        try {
            core.solve(new long[] {4L, -1L, 6L});
        } catch (Errors.ModuleException expected) {
            threw = true;
        }
        if (!threw) {
            throw new AssertionError("negative dimension must fail");
        }
        Invariants.ensure(true, "unit ok");
    }
}
