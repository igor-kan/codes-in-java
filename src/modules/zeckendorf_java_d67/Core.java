package com.igorkan.modules.zeckendorf_java_d67;

import java.util.*;

public final class Core implements Contract {
    public static long[] fibonacciTable(long limit) {
        ArrayList<Long> fib = new ArrayList<>();
        fib.add(1L);
        fib.add(2L);
        while (true) {
            long last = fib.get(fib.size() - 1);
            long prev = fib.get(fib.size() - 2);
            if (last > limit || prev > limit - last) {
                break;
            }
            fib.add(last + prev);
        }
        long[] out = new long[fib.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = fib.get(i);
        }
        return out;
    }

    @Override
    public Types.ZeckendorfForm represent(long n) {
        if (n <= 0L) {
            return new Types.ZeckendorfForm(new int[0], 0L);
        }
        long[] fib = fibonacciTable(n);
        ArrayList<Integer> indices = new ArrayList<>();
        long total = 0L;
        long remaining = n;
        int i = fib.length - 1;
        while (i >= 0) {
            if (fib[i] <= remaining) {
                indices.add(i);
                total += fib[i];
                remaining -= fib[i];
                i -= 2;
            } else {
                i--;
            }
        }
        int[] out = new int[indices.size()];
        for (int k = 0; k < out.length; k++) {
            out[k] = indices.get(out.length - 1 - k);
        }
        return new Types.ZeckendorfForm(out, total);
    }
}
