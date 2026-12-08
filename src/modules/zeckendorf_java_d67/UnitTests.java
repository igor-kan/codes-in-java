package com.igorkan.modules.zeckendorf_java_d67;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.ZeckendorfForm zero = core.represent(0L);
    if (zero.indices().length != 0 || zero.total() != 0L) {
        throw new AssertionError("zero form");
    }
    Types.ZeckendorfForm one = core.represent(1L);
    if (one.indices().length != 1 || one.indices()[0] != 0 || one.total() != 1L) {
        throw new AssertionError("one form");
    }
    Types.ZeckendorfForm ten = core.represent(10L);
    if (ten.total() != 10L || ten.indices().length != 2
            || ten.indices()[0] != 1 || ten.indices()[1] != 4) {
        throw new AssertionError("ten form");
    }
    Types.ZeckendorfForm hundred = core.represent(100L);
    if (hundred.total() != 100L) {
        throw new AssertionError("hundred total");
    }
    long[] fib = Core.fibonacciTable(100L);
    long sum = 0L;
    int prev = -2;
    for (int index : hundred.indices()) {
        if (index < 0 || index >= fib.length) {
            throw new AssertionError("index out of range");
        }
        if (index - prev < 2) {
            throw new AssertionError("consecutive indices");
        }
        prev = index;
        sum += fib[index];
    }
    if (sum != 100L) {
        throw new AssertionError("hundred reconstruction " + sum);
    }
    Types.ZeckendorfForm negative = core.represent(-7L);
    if (negative.indices().length != 0 || negative.total() != 0L) {
        throw new AssertionError("negative form");
    }
        Invariants.ensure(true, "unit ok");
    }
}
