package com.igorkan.modules.minhash_bottomk_java_d63;

import java.util.*;

public final class Core implements Contract {
    private static long hashToken(String token) {
        long h = 0xcbf29ce484222325L;
        for (int i = 0; i < token.length(); i++) {
            h ^= token.charAt(i);
            h *= 0x100000001b3L;
        }
        h ^= h >>> 33;
        h *= 0xff51afd7ed558ccdL;
        h ^= h >>> 33;
        return h;
    }

    @Override
    public long[] signature(java.util.List<String> tokens, int k) {
        if (tokens == null || k <= 0) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "invalid sketch request");
        }
        int n = tokens.size();
        long[] hashes = new long[n];
        for (int i = 0; i < n; i++) {
            String token = tokens.get(i);
            if (token == null) {
                throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "null token");
            }
            hashes[i] = hashToken(token);
        }
        java.util.Arrays.sort(hashes);
        long[] distinct = new long[n];
        int m = 0;
        for (long value : hashes) {
            if (m == 0 || distinct[m - 1] != value) {
                distinct[m] = value;
                m++;
            }
        }
        return java.util.Arrays.copyOf(distinct, Math.min(k, m));
    }

    @Override
    public double jaccard(long[] a, long[] b) {
        if (a == null || b == null) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "null sketch");
        }
        if (a.length == 0 && b.length == 0) {
            return 1.0;
        }
        if (a.length == 0 || b.length == 0) {
            return 0.0;
        }
        int i = 0;
        int j = 0;
        int intersection = 0;
        while (i < a.length && j < b.length) {
            if (a[i] == b[j]) {
                intersection++;
                i++;
                j++;
            } else if (a[i] < b[j]) {
                i++;
            } else {
                j++;
            }
        }
        int denominator = Math.min(a.length, b.length);
        return intersection / (double) denominator;
    }
}
