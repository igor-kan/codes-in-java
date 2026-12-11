package com.igorkan.modules.extended_gcd_java_d69;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.GCDResult basic = core.extendedGCD(30L, 18L);
    if (basic.gcd() != 6L || 30L * basic.x() + 18L * basic.y() != 6L) {
        throw new AssertionError("basic bezout");
    }
    Types.GCDResult coprime = core.extendedGCD(13L, 17L);
    if (coprime.gcd() != 1L || 13L * coprime.x() + 17L * coprime.y() != 1L) {
        throw new AssertionError("coprime bezout");
    }
    Types.GCDResult negative = core.extendedGCD(-4L, 6L);
    if (negative.gcd() != 2L || -4L * negative.x() + 6L * negative.y() != 2L) {
        throw new AssertionError("negative bezout");
    }
    if (core.extendedGCD(0L, 5L).gcd() != 5L) {
        throw new AssertionError("left zero");
    }
    if (core.extendedGCD(7L, 0L).gcd() != 7L) {
        throw new AssertionError("right zero");
    }
    Types.GCDResult both = core.extendedGCD(0L, 0L);
    if (both.gcd() != 0L || both.x() != 1L || both.y() != 0L) {
        throw new AssertionError("both zero");
    }
        Invariants.ensure(true, "unit ok");
    }
}
