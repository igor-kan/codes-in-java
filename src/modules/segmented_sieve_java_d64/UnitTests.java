package com.igorkan.modules.segmented_sieve_java_d64;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        Types.SieveResult first = core.primesInRange(0, 30);
        int[] wantFirst = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        if (first.count() != 10 || !java.util.Arrays.equals(first.primes(), wantFirst)) {
            throw new AssertionError("0..30 primes " + java.util.Arrays.toString(first.primes()));
        }
        int[] wantMiddle = {11, 13, 17, 19};
        Types.SieveResult middle = core.primesInRange(10, 20);
        if (!java.util.Arrays.equals(middle.primes(), wantMiddle)) {
            throw new AssertionError("10..20 primes " + java.util.Arrays.toString(middle.primes()));
        }
        if (core.primesInRange(14, 16).count() != 0) {
            throw new AssertionError("14..16 must be empty");
        }
        if (!java.util.Arrays.equals(core.primesInRange(2, 2).primes(), new int[] {2})) {
            throw new AssertionError("2 must be prime");
        }
        boolean threw = false;
        try {
            core.primesInRange(9, 3);
        } catch (Errors.ModuleException expected) {
            threw = true;
        }
        if (!threw) {
            throw new AssertionError("inverted interval must fail");
        }
        Invariants.ensure(true, "unit ok");
    }
}
