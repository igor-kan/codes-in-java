package com.igorkan.modules.max_product_subarray_java_d69;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    if (core.maxProduct(new long[]{2, 3, -2, 4}) != 6L) {
        throw new AssertionError("classic product");
    }
    if (core.maxProduct(new long[]{-2, 0, -1}) != 0L) {
        throw new AssertionError("zero barrier");
    }
    if (core.maxProduct(new long[]{-2, -3, -4}) != 12L) {
        throw new AssertionError("double negative");
    }
    if (core.maxProduct(new long[]{2, -5, -2, -4, 3}) != 24L) {
        throw new AssertionError("wrapped product");
    }
    if (core.maxProduct(new long[]{-2}) != -2L) {
        throw new AssertionError("single negative");
    }
    if (core.maxProduct(new long[]{0, 2}) != 2L) {
        throw new AssertionError("leading zero");
    }
    if (core.maxProduct(new long[]{}) != 0L) {
        throw new AssertionError("empty product");
    }
        Invariants.ensure(true, "unit ok");
    }
}
