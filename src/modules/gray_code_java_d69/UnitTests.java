package com.igorkan.modules.gray_code_java_d69;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.GraySequence sequence = core.buildGraySequence(3);
    if (sequence.bits() != 3
            || !java.util.Arrays.equals(sequence.codes(), new long[]{0, 1, 3, 2, 6, 7, 5, 4})) {
        throw new AssertionError("three-bit sequence");
    }
    for (long value = 0L; value < 64L; value++) {
        if (core.grayDecode(core.grayEncode(value)) != value) {
            throw new AssertionError("round trip " + value);
        }
    }
    if (core.grayEncode(0L) != 0L || core.grayDecode(0L) != 0L) {
        throw new AssertionError("zero mapping");
    }
    if (core.grayEncode(5L) != 7L || core.grayDecode(7L) != 5L) {
        throw new AssertionError("canonical mapping");
    }
    Types.GraySequence zero = core.buildGraySequence(0);
    if (zero.codes().length != 1 || zero.codes()[0] != 0L) {
        throw new AssertionError("zero-bit sequence");
    }
    Types.GraySequence invalid = core.buildGraySequence(-1);
    if (invalid.codes().length != 0) {
        throw new AssertionError("negative bits accepted");
    }
        Invariants.ensure(true, "unit ok");
    }
}
