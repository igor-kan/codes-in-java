package com.igorkan.modules.ntt_convolution_java_d63;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        long[] product = core.convolve(new long[] {1L, 2L, 3L}, new long[] {4L, 5L, 6L});
        long[] want = {4L, 13L, 28L, 27L, 18L};
        if (!java.util.Arrays.equals(product, want)) {
            throw new AssertionError("product " + java.util.Arrays.toString(product));
        }
        long[] swapped = core.convolve(new long[] {4L, 5L, 6L}, new long[] {1L, 2L, 3L});
        if (!java.util.Arrays.equals(swapped, want)) {
            throw new AssertionError("commutativity failed");
        }
        if (core.convolve(new long[0], new long[] {1L}).length != 0) {
            throw new AssertionError("empty input must yield empty output");
        }
        long[] negative = core.convolve(new long[] {-1L, 2L}, new long[] {3L, -4L});
        long mod = 998244353L;
        if (negative[0] != (mod - 3L) || negative[1] != 10L || negative[2] != (mod - 8L)) {
            throw new AssertionError("negative residues " + java.util.Arrays.toString(negative));
        }
        Invariants.ensure(true, "unit ok");
    }
}
