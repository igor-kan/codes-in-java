package com.igorkan.modules.sqrt_decomposition_java_d65;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.SqrtArray build(int[] data) {
        int n = data.length;
        int blockSize = Math.max(1, (int) Math.sqrt(Math.max(1, n)));
        int blocks = (n + blockSize - 1) / blockSize;
        long[] values = new long[n];
        long[] blockSum = new long[blocks];
        long[] lazy = new long[blocks];
        for (int i = 0; i < n; i++) {
            values[i] = data[i];
            blockSum[i / blockSize] += data[i];
        }
        return new Types.SqrtArray(values, blockSum, lazy, blockSize);
    }

    private static int blockLength(Types.SqrtArray array, int block) {
        int start = block * array.blockSize;
        return Math.min(array.blockSize, array.values.length - start);
    }

    private static void requireRange(Types.SqrtArray array, int left, int right) {
        if (array == null || left < 0 || right < left || right >= array.values.length) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "range out of bounds");
        }
    }

    @Override
    public void rangeAdd(Types.SqrtArray array, int left, int right, long delta) {
        requireRange(array, left, right);
        int blockSize = array.blockSize;
        int leftBlock = left / blockSize;
        int rightBlock = right / blockSize;
        if (leftBlock == rightBlock) {
            for (int i = left; i <= right; i++) {
                array.values[i] += delta;
            }
            array.blockSum[leftBlock] += delta * (right - left + 1L);
            return;
        }
        int leftEnd = (leftBlock + 1) * blockSize;
        for (int i = left; i < leftEnd && i < array.values.length; i++) {
            array.values[i] += delta;
        }
        array.blockSum[leftBlock] += delta * (leftEnd - left);
        for (int block = leftBlock + 1; block < rightBlock; block++) {
            array.lazy[block] += delta;
        }
        int rightStart = rightBlock * blockSize;
        for (int i = rightStart; i <= right; i++) {
            array.values[i] += delta;
        }
        array.blockSum[rightBlock] += delta * (right - rightStart + 1L);
    }

    @Override
    public long rangeSum(Types.SqrtArray array, int left, int right) {
        requireRange(array, left, right);
        int blockSize = array.blockSize;
        int leftBlock = left / blockSize;
        int rightBlock = right / blockSize;
        long total = 0L;
        if (leftBlock == rightBlock) {
            for (int i = left; i <= right; i++) {
                total += array.values[i];
            }
            total += array.lazy[leftBlock] * (right - left + 1L);
            return total;
        }
        int leftEnd = (leftBlock + 1) * blockSize;
        for (int i = left; i < leftEnd && i < array.values.length; i++) {
            total += array.values[i];
        }
        total += array.lazy[leftBlock] * (leftEnd - left);
        for (int block = leftBlock + 1; block < rightBlock; block++) {
            total += array.blockSum[block] + array.lazy[block] * blockLength(array, block);
        }
        int rightStart = rightBlock * blockSize;
        for (int i = rightStart; i <= right; i++) {
            total += array.values[i];
        }
        total += array.lazy[rightBlock] * (right - rightStart + 1L);
        return total;
    }
}
