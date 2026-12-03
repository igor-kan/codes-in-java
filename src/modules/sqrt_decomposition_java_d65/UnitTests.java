package com.igorkan.modules.sqrt_decomposition_java_d65;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        Types.SqrtArray array = core.build(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
        if (core.rangeSum(array, 0, 9) != 55L) {
            throw new AssertionError("initial total " + core.rangeSum(array, 0, 9));
        }
        core.rangeAdd(array, 2, 5, 10L);
        if (core.rangeSum(array, 0, 9) != 95L) {
            throw new AssertionError("after add total " + core.rangeSum(array, 0, 9));
        }
        if (core.rangeSum(array, 3, 4) != 29L) {
            throw new AssertionError("inner range " + core.rangeSum(array, 3, 4));
        }
        core.rangeAdd(array, 0, 0, 5L);
        if (core.rangeSum(array, 0, 0) != 6L) {
            throw new AssertionError("single element " + core.rangeSum(array, 0, 0));
        }
        Types.SqrtArray one = core.build(new int[] {7});
        core.rangeAdd(one, 0, 0, -2L);
        if (core.rangeSum(one, 0, 0) != 5L) {
            throw new AssertionError("tiny array " + core.rangeSum(one, 0, 0));
        }
        Invariants.ensure(true, "unit ok");
    }
}
