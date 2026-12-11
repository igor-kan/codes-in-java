package com.igorkan.modules.gray_code_java_d69;

import java.util.*;

public final class Core implements Contract {
    @Override
    public long grayEncode(long value) {
        return value ^ (value >>> 1);
    }

    @Override
    public long grayDecode(long code) {
        long result = code;
        for (long shifted = code >>> 1; shifted != 0L; shifted >>>= 1) {
            result ^= shifted;
        }
        return result;
    }

    @Override
    public Types.GraySequence buildGraySequence(int bits) {
        if (bits < 0 || bits > 20) {
            return new Types.GraySequence(bits, new long[0]);
        }
        int count = 1 << bits;
        long[] codes = new long[count];
        for (int i = 0; i < count; i++) {
            codes[i] = grayEncode(i);
        }
        return new Types.GraySequence(bits, codes);
    }
}
