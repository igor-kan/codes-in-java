package com.igorkan.modules.range_coder_arith_java_d62;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core c = new Core();
        long seed = 0xcafebabedeadbeefL;
        for (int trial = 0; trial < 60; trial++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int length = (int) ((seed >>> 1) % 48);
            byte[] payload = new byte[length];
            for (int i = 0; i < length; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                payload[i] = (byte) ((seed >>> 1) % 256);
            }
            byte[] encoded = c.encode(payload);
            if (encoded.length == 0) throw new AssertionError("empty encoding");
            if (!java.util.Arrays.equals(c.decode(encoded), payload)) {
                throw new AssertionError("trial " + trial + " roundtrip mismatch");
            }
        }
        byte[] skewed = new byte[200];
        for (int i = 0; i < skewed.length; i++) skewed[i] = (byte) (i % 3);
        if (c.encode(skewed).length >= skewed.length) {
            throw new AssertionError("low-entropy stream must compress");
        }
        if (c.stats(skewed, c.encode(skewed)).outputBytes() <= 0) {
            throw new AssertionError("stats output bytes");
        }
    }
}
