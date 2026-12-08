package com.igorkan.modules.binary_gcd_java_d67;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    if (core.gcd(48L, 18L) != 6L) {
        throw new AssertionError("gcd(48,18)");
    }
    if (core.gcd(18L, 48L) != 6L) {
        throw new AssertionError("gcd(18,48)");
    }
    if (core.gcd(0L, 5L) != 5L) {
        throw new AssertionError("gcd(0,5)");
    }
    if (core.gcd(5L, 0L) != 5L) {
        throw new AssertionError("gcd(5,0)");
    }
    if (core.gcd(0L, 0L) != 0L) {
        throw new AssertionError("gcd(0,0)");
    }
    if (core.gcd(17L, 13L) != 1L) {
        throw new AssertionError("gcd(17,13)");
    }
    if (core.gcd(1024L, 256L) != 256L) {
        throw new AssertionError("gcd(1024,256)");
    }
    if (core.gcd(-12L, 18L) != 6L) {
        throw new AssertionError("gcd(-12,18)");
    }
    if (core.gcd(1000000000L, 750000000L) != 250000000L) {
        throw new AssertionError("large gcd");
    }
        Invariants.ensure(true, "unit ok");
    }
}
