package com.igorkan.modules.modular_pow_java_d68;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 556677L;
    for (int trial = 0; trial < 250; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long base = Math.floorMod(seed, 1000000000L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long exponent = Math.floorMod(seed, 1000L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long modulus = 1L + Math.floorMod(seed, 999999999L);
        long want = java.math.BigInteger.valueOf(base)
                .modPow(java.math.BigInteger.valueOf(exponent), java.math.BigInteger.valueOf(modulus))
                .longValue();
        Types.ModPower report = core.pow(base, exponent, modulus);
        if (report.value() != want) {
            throw new AssertionError("trial " + trial + " got " + report.value() + " want " + want);
        }
        if (report.value() < 0L || report.value() >= modulus) {
            throw new AssertionError("trial " + trial + " range");
        }
    }
    }
}
