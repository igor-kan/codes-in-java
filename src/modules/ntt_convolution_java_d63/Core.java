package com.igorkan.modules.ntt_convolution_java_d63;

import java.util.*;

public final class Core implements Contract {
    private static final long MOD = 998244353L;
    private static final long ROOT = 3L;

    private static long modPow(long base, long exponent) {
        long result = 1L;
        long current = base % MOD;
        long e = exponent;
        while (e > 0L) {
            if ((e & 1L) == 1L) {
                result = result * current % MOD;
            }
            current = current * current % MOD;
            e >>= 1;
        }
        return result;
    }

    private static void transform(long[] values, boolean invert) {
        int n = values.length;
        int j = 0;
        for (int i = 1; i < n; i++) {
            int bit = n >> 1;
            while ((j & bit) != 0) {
                j ^= bit;
                bit >>= 1;
            }
            j ^= bit;
            if (i < j) {
                long tmp = values[i];
                values[i] = values[j];
                values[j] = tmp;
            }
        }
        for (int len = 2; len <= n; len <<= 1) {
            long root = modPow(ROOT, (MOD - 1L) / len);
            if (invert) {
                root = modPow(root, MOD - 2L);
            }
            int half = len >> 1;
            for (int start = 0; start < n; start += len) {
                long weight = 1L;
                for (int k = 0; k < half; k++) {
                    long even = values[start + k];
                    long odd = values[start + k + half] * weight % MOD;
                    values[start + k] = (even + odd) % MOD;
                    values[start + k + half] = (even - odd + MOD) % MOD;
                    weight = weight * root % MOD;
                }
            }
        }
        if (invert) {
            long invN = modPow(n, MOD - 2L);
            for (int i = 0; i < n; i++) {
                values[i] = values[i] * invN % MOD;
            }
        }
    }

    @Override
    public long[] convolve(long[] a, long[] b) {
        if (a == null || b == null) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "null polynomial");
        }
        if (a.length == 0 || b.length == 0) {
            return new long[0];
        }
        if (a.length > 1_000_000 || b.length > 1_000_000) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "polynomial too large");
        }
        int needed = a.length + b.length - 1;
        int n = 1;
        while (n < needed) {
            n <<= 1;
        }
        long[] fa = java.util.Arrays.copyOf(a, n);
        long[] fb = java.util.Arrays.copyOf(b, n);
        for (int i = 0; i < n; i++) {
            fa[i] %= MOD;
            if (fa[i] < 0L) {
                fa[i] += MOD;
            }
            fb[i] %= MOD;
            if (fb[i] < 0L) {
                fb[i] += MOD;
            }
        }
        transform(fa, false);
        transform(fb, false);
        for (int i = 0; i < n; i++) {
            fa[i] = fa[i] * fb[i] % MOD;
        }
        transform(fa, true);
        long[] out = new long[needed];
        System.arraycopy(fa, 0, out, 0, needed);
        return out;
    }
}
