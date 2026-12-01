package com.igorkan.modules.segmented_sieve_java_d64;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.SieveResult primesInRange(int low, int high) {
        if (low < 0 || high < low) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "invalid interval");
        }
        if ((long) high - low > 10_000_000L) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "interval too wide");
        }
        if (high < 2) {
            return new Types.SieveResult(0, new int[0]);
        }
        int limit = (int) Math.sqrt((double) high);
        boolean[] base = new boolean[limit + 1];
        java.util.Arrays.fill(base, true);
        if (limit >= 0) {
            base[0] = false;
        }
        if (limit >= 1) {
            base[1] = false;
        }
        for (int p = 2; (long) p * p <= limit; p++) {
            if (base[p]) {
                for (int q = p * p; q <= limit; q += p) {
                    base[q] = false;
                }
            }
        }
        int size = high - low + 1;
        boolean[] segment = new boolean[size];
        java.util.Arrays.fill(segment, true);
        for (long p = 2; p <= limit; p++) {
            if (!base[(int) p]) {
                continue;
            }
            long begin = Math.max(p * p, ((low + p - 1L) / p) * p);
            for (long q = begin; q <= high; q += p) {
                segment[(int) (q - low)] = false;
            }
        }
        if (low == 0) {
            segment[0] = false;
            if (size > 1) {
                segment[1] = false;
            }
        } else if (low == 1) {
            segment[0] = false;
        }
        int count = 0;
        for (boolean flag : segment) {
            if (flag) {
                count++;
            }
        }
        int[] primes = new int[count];
        int cursor = 0;
        for (int i = 0; i < size; i++) {
            if (segment[i]) {
                primes[cursor] = low + i;
                cursor++;
            }
        }
        return new Types.SieveResult(count, primes);
    }
}
