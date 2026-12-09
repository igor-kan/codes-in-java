package com.igorkan.modules.crc32_ieee_java_d68;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    if (core.compute(new byte[0]).value() != 0) {
        throw new AssertionError("empty checksum");
    }
    byte[] digits = "123456789".getBytes(java.nio.charset.StandardCharsets.US_ASCII);
    if (core.compute(digits).value() != 0xCBF43926) {
        throw new AssertionError("canonical residue " + core.compute(digits).value());
    }
    byte[] letter = "a".getBytes(java.nio.charset.StandardCharsets.US_ASCII);
    if (core.compute(letter).value() != 0xE8B7BE43) {
        throw new AssertionError("single a " + core.compute(letter).value());
    }
    byte[] repeated = "aaaa".getBytes(java.nio.charset.StandardCharsets.US_ASCII);
    int four = core.compute(repeated).value();
    int again = core.compute("aaaa".getBytes(java.nio.charset.StandardCharsets.US_ASCII)).value();
    if (four != again) {
        throw new AssertionError("determinism");
    }
        Invariants.ensure(true, "unit ok");
    }
}
