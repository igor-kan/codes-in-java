package com.igorkan.modules.leftist_heap_java_d63;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core heap = new Core();
        long seed = 0x0123456789abcdefL;
        long[] values = new long[200];
        for (int i = 0; i < values.length; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            values[i] = seed >> 33;
            heap.insert(values[i]);
        }
        if (heap.size() != values.length) {
            throw new AssertionError("size mismatch after inserts");
        }
        long previous = Long.MIN_VALUE;
        int popped = 0;
        while (heap.size() > 0) {
            long value = heap.popMin();
            if (value < previous) {
                throw new AssertionError("ordering violated");
            }
            previous = value;
            popped++;
        }
        if (popped != values.length || heap.size() != 0) {
            throw new AssertionError("pop count mismatch");
        }
        java.util.Arrays.sort(values);
        Core rebuilt = new Core();
        for (long value : values) {
            rebuilt.insert(value);
        }
        for (long expected : values) {
            if (rebuilt.popMin() != expected) {
                throw new AssertionError("sorted rebuild mismatch");
            }
        }
    }
}
