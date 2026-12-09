package com.igorkan.modules.modular_pow_java_d68;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.ModPower pow(long base, long exponent, long modulus) {
        if (modulus <= 0L) {
            throw new IllegalArgumentException("modulus must be positive");
        }
        if (exponent < 0L) {
            throw new IllegalArgumentException("exponent must be non-negative");
        }
        long result = 1L % modulus;
        long factor = Math.floorMod(base, modulus);
        long e = exponent;
        while (e > 0L) {
            if ((e & 1L) != 0L) {
                result = (result * factor) % modulus;
            }
            factor = (factor * factor) % modulus;
            e >>= 1;
        }
        return new Types.ModPower(base, exponent, modulus, result);
    }
}
