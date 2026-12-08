package com.igorkan.modules.binary_gcd_java_d67;

import java.util.*;

public final class Core implements Contract {
    @Override
    public long gcd(long a, long b) {
        long x = a < 0L ? -a : a;
        long y = b < 0L ? -b : b;
        if (x == 0L) {
            return y;
        }
        if (y == 0L) {
            return x;
        }
        int shift = 0;
        while (((x | y) & 1L) == 0L) {
            x >>>= 1;
            y >>>= 1;
            shift++;
        }
        while ((x & 1L) == 0L) {
            x >>>= 1;
        }
        while (y != 0L) {
            while ((y & 1L) == 0L) {
                y >>>= 1;
            }
            if (x > y) {
                long t = x;
                x = y;
                y = t;
            }
            y -= x;
        }
        return x << shift;
    }
}
