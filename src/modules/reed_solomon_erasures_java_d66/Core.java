package com.igorkan.modules.reed_solomon_erasures_java_d66;

import java.util.*;

public final class Core implements Contract {
    private static int gfMul(int a, int b) {
        int product = 0;
        int x = a & 0xFF;
        int y = b & 0xFF;
        for (int i = 0; i < 8; i++) {
            if ((y & 1) != 0) {
                product ^= x;
            }
            int high = x & 0x80;
            x = (x << 1) & 0xFF;
            if (high != 0) {
                x ^= 0x1D;
            }
            y >>= 1;
        }
        return product & 0xFF;
    }

    private static int gfPow(int base, int exponent) {
        int result = 1;
        int value = base & 0xFF;
        int e = exponent;
        while (e > 0) {
            if ((e & 1) != 0) {
                result = gfMul(result, value);
            }
            value = gfMul(value, value);
            e >>= 1;
        }
        return result;
    }

    private static int gfInv(int a) {
        if (a == 0) {
            return -1;
        }
        return gfPow(a, 254);
    }

    private static int rsEval(int[] xs, int[] ys, int x) {
        int acc = 0;
        for (int i = 0; i < xs.length; i++) {
            int numerator = 1;
            int denominator = 1;
            for (int j = 0; j < xs.length; j++) {
                if (i == j) {
                    continue;
                }
                numerator = gfMul(numerator, x ^ xs[j]);
                denominator = gfMul(denominator, xs[i] ^ xs[j]);
            }
            int inverse = gfInv(denominator);
            if (inverse < 0) {
                continue;
            }
            acc ^= gfMul(ys[i], gfMul(numerator, inverse));
        }
        return acc & 0xFF;
    }

    @Override
    public int[] encode(Types.RsLayout layout, int[] message) {
        int n = layout.n();
        int k = layout.k();
        if (n <= 0 || k <= 0 || k > n || n > 256 || message.length < k) {
            return new int[0];
        }
        int[] xs = new int[k];
        int[] ys = new int[k];
        for (int i = 0; i < k; i++) {
            xs[i] = i;
            ys[i] = message[i] & 0xFF;
        }
        int[] out = new int[n];
        for (int t = 0; t < n; t++) {
            out[t] = rsEval(xs, ys, t);
        }
        return out;
    }

    @Override
    public int[] decode(Types.RsLayout layout, int[] received, boolean[] erased) {
        int n = layout.n();
        int k = layout.k();
        if (n <= 0 || k <= 0 || k > n || received.length < n) {
            return null;
        }
        int[] present = new int[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (i < erased.length && erased[i]) {
                continue;
            }
            present[count++] = i;
        }
        if (count < k) {
            return null;
        }
        int[] xs = new int[k];
        int[] ys = new int[k];
        for (int i = 0; i < k; i++) {
            xs[i] = present[i];
            ys[i] = received[present[i]] & 0xFF;
        }
        int[] out = new int[n];
        for (int t = 0; t < n; t++) {
            out[t] = rsEval(xs, ys, t);
        }
        for (int i = 0; i < count; i++) {
            int index = present[i];
            if (out[index] != (received[index] & 0xFF)) {
                return null;
            }
        }
        return out;
    }
}
