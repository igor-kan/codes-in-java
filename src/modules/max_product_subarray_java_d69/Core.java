package com.igorkan.modules.max_product_subarray_java_d69;

import java.util.*;

public final class Core implements Contract {
    @Override
    public long maxProduct(long[] values) {
        if (values == null || values.length == 0) {
            return 0L;
        }
        Types.ProductState state = new Types.ProductState(values[0], values[0]);
        long best = values[0];
        for (int i = 1; i < values.length; i++) {
            long v = values[i];
            long a = state.max() * v;
            long b = state.min() * v;
            long hi = Math.max(Math.max(a, b), v);
            long lo = Math.min(Math.min(a, b), v);
            state = new Types.ProductState(hi, lo);
            if (hi > best) {
                best = hi;
            }
        }
        return best;
    }
}
