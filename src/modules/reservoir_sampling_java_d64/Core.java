package com.igorkan.modules.reservoir_sampling_java_d64;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.SampleAudit sample(int streamSize, int k, long seed) {
        if (streamSize < 0 || k < 0) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "sizes must be non-negative");
        }
        int take = Math.min(k, streamSize);
        int[] reservoir = new int[take];
        for (int i = 0; i < take; i++) {
            reservoir[i] = i;
        }
        long state = seed;
        for (int i = take; i < streamSize; i++) {
            state = state * 6364136223846793005L + 1442695040888963407L;
            long slot = (state >>> 1) % (i + 1L);
            if (slot < take) {
                reservoir[(int) slot] = i;
            }
        }
        return new Types.SampleAudit(reservoir, take);
    }
}
