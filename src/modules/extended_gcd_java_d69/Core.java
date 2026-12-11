package com.igorkan.modules.extended_gcd_java_d69;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.GCDResult extendedGCD(long a, long b) {
        long oldR = a;
        long r = b;
        long oldS = 1L;
        long s = 0L;
        long oldT = 0L;
        long t = 1L;
        while (r != 0L) {
            long q = oldR / r;
            long nextR = oldR - q * r;
            oldR = r;
            r = nextR;
            long nextS = oldS - q * s;
            oldS = s;
            s = nextS;
            long nextT = oldT - q * t;
            oldT = t;
            t = nextT;
        }
        if (oldR < 0L) {
            return new Types.GCDResult(-oldR, -oldS, -oldT);
        }
        return new Types.GCDResult(oldR, oldS, oldT);
    }
}
