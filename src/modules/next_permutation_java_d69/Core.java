package com.igorkan.modules.next_permutation_java_d69;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.PermutationStep next(long[] values) {
        long[] out = java.util.Arrays.copyOf(values, values.length);
        int n = out.length;
        if (n < 2) {
            return new Types.PermutationStep(false, out);
        }
        int i = n - 2;
        while (i >= 0 && out[i] >= out[i + 1]) {
            i--;
        }
        if (i < 0) {
            return new Types.PermutationStep(false, out);
        }
        int j = n - 1;
        while (out[j] <= out[i]) {
            j--;
        }
        long tmp = out[i];
        out[i] = out[j];
        out[j] = tmp;
        for (int l = i + 1, r = n - 1; l < r; l++, r--) {
            tmp = out[l];
            out[l] = out[r];
            out[r] = tmp;
        }
        return new Types.PermutationStep(true, out);
    }
}
