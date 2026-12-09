package com.igorkan.modules.modular_pow_java_d68;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.ModPower basic = core.pow(2L, 10L, 1000L);
    if (basic.value() != 24L || basic.modulus() != 1000L) {
        throw new AssertionError("2^10 mod 1000 = " + basic.value());
    }
    if (core.pow(3L, 0L, 7L).value() != 1L) {
        throw new AssertionError("zero exponent");
    }
    if (core.pow(5L, 3L, 1L).value() != 0L) {
        throw new AssertionError("modulus one");
    }
    if (core.pow(-3L, 3L, 7L).value() != 1L) {
        throw new AssertionError("negative base");
    }
    if (core.pow(7L, 128L, 13L).value() != core.pow(7L, 128L, 13L).value()) {
        throw new AssertionError("determinism");
    }
    Types.ModPower echo = core.pow(11L, 5L, 97L);
    if (echo.base() != 11L || echo.exponent() != 5L) {
        throw new AssertionError("echo fields");
    }
    boolean rejected = false;
    try {
        core.pow(1L, 1L, 0L);
    } catch (IllegalArgumentException expected) {
        rejected = true;
    }
    if (!rejected) {
        throw new AssertionError("zero modulus accepted");
    }
        Invariants.ensure(true, "unit ok");
    }
}
