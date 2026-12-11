package com.igorkan.modules.gray_code_java_d69;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 690600L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long value = seed ^ (seed >>> 17);
        if (core.grayDecode(core.grayEncode(value)) != value) {
            throw new AssertionError("trial " + trial + " round trip");
        }
    }
    for (int bits = 0; bits <= 12; bits++) {
        Types.GraySequence sequence = core.buildGraySequence(bits);
        if (sequence.bits() != bits) {
            throw new AssertionError("bits field " + bits);
        }
        if (sequence.codes().length != (1 << bits)) {
            throw new AssertionError("bits " + bits + " length");
        }
        if (sequence.codes()[0] != 0L) {
            throw new AssertionError("bits " + bits + " first code");
        }
        boolean[] seen = new boolean[1 << bits];
        for (int i = 0; i < sequence.codes().length; i++) {
            long code = sequence.codes()[i];
            int slot = (int) code;
            if (slot < 0 || slot >= (1 << bits) || seen[slot]) {
                throw new AssertionError("bits " + bits + " duplicate or range");
            }
            seen[slot] = true;
            if (i > 0 && Long.bitCount(sequence.codes()[i - 1] ^ code) != 1) {
                throw new AssertionError("bits " + bits + " transition " + i);
            }
        }
    }
    }
}
