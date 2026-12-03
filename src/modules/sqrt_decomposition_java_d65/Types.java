package com.igorkan.modules.sqrt_decomposition_java_d65;

public final class Types {
    private Types() {}
    public static final class SqrtArray {
        final long[] values;
        final long[] blockSum;
        final long[] lazy;
        final int blockSize;

        SqrtArray(long[] values, long[] blockSum, long[] lazy, int blockSize) {
            this.values = values;
            this.blockSum = blockSum;
            this.lazy = lazy;
            this.blockSize = blockSize;
        }
    }
}
