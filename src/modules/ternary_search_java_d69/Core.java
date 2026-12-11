package com.igorkan.modules.ternary_search_java_d69;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.PeakResult ternarySearchMax(long[] values) {
        int n = values.length;
        if (n == 0) {
            return new Types.PeakResult(-1, 0L);
        }
        int lo = 0;
        int hi = n - 1;
        while (hi - lo > 2) {
            int m1 = lo + (hi - lo) / 3;
            int m2 = hi - (hi - lo) / 3;
            if (values[m1] < values[m2]) {
                lo = m1 + 1;
            } else {
                hi = m2 - 1;
            }
        }
        int best = lo;
        for (int i = lo + 1; i <= hi; i++) {
            if (values[i] > values[best]) {
                best = i;
            }
        }
        return new Types.PeakResult(best, values[best]);
    }
}
