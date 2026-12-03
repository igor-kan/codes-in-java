package com.igorkan.modules.xor_linear_basis_java_d65;

import java.util.*;

public final class Core implements Contract {
    private static long[] buildBasis(long[] values) {
        long[] basis = new long[64];
        for (long value : values) {
            long x = value;
            for (int bit = 63; bit >= 0; bit--) {
                if (((x >>> bit) & 1L) == 0L) {
                    continue;
                }
                if (basis[bit] == 0L) {
                    basis[bit] = x;
                    break;
                }
                x ^= basis[bit];
            }
        }
        return basis;
    }

    @Override
    public long maxSubsetXor(long[] values) {
        long[] basis = buildBasis(values);
        long result = 0L;
        for (int bit = 63; bit >= 0; bit--) {
            if ((result ^ basis[bit]) > result) {
                result ^= basis[bit];
            }
        }
        return result;
    }

    @Override
    public int basisRank(long[] values) {
        long[] basis = buildBasis(values);
        int rank = 0;
        for (long entry : basis) {
            if (entry != 0L) {
                rank++;
            }
        }
        return rank;
    }

    @Override
    public Types.BasisView summarize(long[] values) {
        return new Types.BasisView(basisRank(values), maxSubsetXor(values));
    }
}
