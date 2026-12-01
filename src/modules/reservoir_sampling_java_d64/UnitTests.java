package com.igorkan.modules.reservoir_sampling_java_d64;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        Types.SampleAudit full = core.sample(5, 5, 123L);
        if (!java.util.Arrays.equals(full.indices(), new int[] {0, 1, 2, 3, 4})) {
            throw new AssertionError("full reservoir " + java.util.Arrays.toString(full.indices()));
        }
        if (core.sample(0, 3, 1L).reservoirSize() != 0) {
            throw new AssertionError("empty stream must yield empty sample");
        }
        if (core.sample(10, 0, 1L).reservoirSize() != 0) {
            throw new AssertionError("zero sample must be empty");
        }
        Types.SampleAudit first = core.sample(50, 7, 987654321L);
        Types.SampleAudit second = core.sample(50, 7, 987654321L);
        if (first.reservoirSize() != 7 || !java.util.Arrays.equals(first.indices(), second.indices())) {
            throw new AssertionError("deterministic sampling failed");
        }
        boolean[] seen = new boolean[50];
        for (int value : first.indices()) {
            if (value < 0 || value >= 50 || seen[value]) {
                throw new AssertionError("invalid or duplicate sampled index " + value);
            }
            seen[value] = true;
        }
        boolean threw = false;
        try {
            core.sample(-1, 3, 0L);
        } catch (Errors.ModuleException expected) {
            threw = true;
        }
        if (!threw) {
            throw new AssertionError("negative stream must fail");
        }
        Invariants.ensure(true, "unit ok");
    }
}
