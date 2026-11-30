package com.igorkan.modules.leftist_heap_java_d63;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core heap = new Core();
        long[] values = {7L, 2L, 9L, 4L, 1L, 8L};
        for (long value : values) {
            heap.insert(value);
        }
        if (heap.size() != 6 || heap.peekMin() != 1L) {
            throw new AssertionError("heap state after inserts");
        }
        long[] want = {1L, 2L, 4L, 7L, 8L, 9L};
        for (long expected : want) {
            if (heap.popMin() != expected) {
                throw new AssertionError("expected " + expected);
            }
        }
        if (heap.size() != 0) {
            throw new AssertionError("heap not empty");
        }
        boolean threw = false;
        try {
            heap.popMin();
        } catch (Errors.ModuleException expected) {
            threw = true;
        }
        if (!threw) {
            throw new AssertionError("empty pop must fail");
        }
        Invariants.ensure(true, "unit ok");
    }
}
