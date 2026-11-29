package com.igorkan.modules.range_coder_arith_java_d62;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        byte[][] cases = {
            {},
            {'a'},
            "hello hello hello".getBytes(java.nio.charset.StandardCharsets.US_ASCII),
            {0, (byte) 255, 1, (byte) 254, (byte) 128, 0, 7},
        };
        for (byte[] input : cases) {
            byte[] encoded = c.encode(input);
            byte[] decoded = c.decode(encoded);
            if (!java.util.Arrays.equals(decoded, input)) {
                throw new AssertionError("roundtrip failed for length " + input.length);
            }
        }
        byte[] longInput = new byte[400];
        for (int i = 0; i < longInput.length; i++) {
            longInput[i] = (byte) ((i * 37 + 11) % 256);
        }
        if (!java.util.Arrays.equals(c.decode(c.encode(longInput)), longInput)) {
            throw new AssertionError("long roundtrip failed");
        }
        byte[] repeated = new byte[1000];
        java.util.Arrays.fill(repeated, (byte) 'a');
        byte[] compressed = c.encode(repeated);
        if (compressed.length >= repeated.length) {
            throw new AssertionError("skewed stream did not compress");
        }
        if (!java.util.Arrays.equals(c.decode(compressed), repeated)) {
            throw new AssertionError("skewed stream roundtrip failed");
        }
        if (c.encode(new byte[] {'a', 'a', 'a', 'a'}).length == 0) {
            throw new AssertionError("empty encoding");
        }
        if (c.stats(longInput, c.encode(longInput)).inputBytes() != 400) {
            throw new AssertionError("stats input bytes");
        }
        Invariants.ensure(true, "unit ok");
    }
}
