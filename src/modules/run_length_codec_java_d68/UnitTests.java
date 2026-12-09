package com.igorkan.modules.run_length_codec_java_d68;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.Run[] runs = core.encode("aaabbbcccd");
    if (runs.length != 4) {
        throw new AssertionError("run count " + runs.length);
    }
    char[] symbols = {'a', 'b', 'c', 'd'};
    int[] lengths = {3, 3, 3, 1};
    for (int i = 0; i < runs.length; i++) {
        if (runs[i].symbol() != symbols[i] || runs[i].length() != lengths[i]) {
            throw new AssertionError("run " + i);
        }
    }
    if (!core.decode(runs).equals("aaabbbcccd")) {
        throw new AssertionError("round trip payload");
    }
    if (core.encode("").length != 0) {
        throw new AssertionError("empty encoding");
    }
    Types.Run[] single = core.encode("abc");
    if (single.length != 3 || single[0].length() != 1 || single[2].symbol() != 'c') {
        throw new AssertionError("distinct symbols");
    }
    if (!core.decode(new Types.Run[0]).isEmpty()) {
        throw new AssertionError("empty decoding");
    }
    Types.Run[] repeated = core.encode("zzzz");
    if (repeated.length != 1 || repeated[0].length() != 4 || repeated[0].symbol() != 'z') {
        throw new AssertionError("repeated symbol");
    }
        Invariants.ensure(true, "unit ok");
    }
}
