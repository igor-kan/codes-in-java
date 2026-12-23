package com.igorkan.modules.heap_sort_siftdown_d73;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
long seed = 730600L;
for (int trial = 0; trial < 160; trial++) {
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int length = (int) ((seed >>> 1) % 41L);
    long[] values = new long[length];
    long[] snapshot = new long[length];
    for (int i = 0; i < length; i++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long value = ((seed >>> 1) % 4001L) - 2000L;
        values[i] = value;
        snapshot[i] = value;
    }
    Types.HeapSortResult result = core.sort(values);
    if (!Arrays.equals(values, snapshot)) {
        throw new AssertionError("trial " + trial + " input mutated");
    }
    if (result.sorted().length != length) {
        throw new AssertionError("trial " + trial + " length mismatch");
    }
    long[] expected = snapshot.clone();
    Arrays.sort(expected);
    if (!Arrays.equals(result.sorted(), expected)) {
        throw new AssertionError("trial " + trial + " sorted mismatch got="
            + Arrays.toString(result.sorted()) + " want=" + Arrays.toString(expected));
    }
    if (result.comparisons() < 0 || result.swaps() < 0) {
        throw new AssertionError("trial " + trial + " negative counters");
    }
    if (length > 1 && result.comparisons() <= 0) {
        throw new AssertionError("trial " + trial + " missing comparisons");
    }
    for (int i = 1; i < result.sorted().length; i++) {
        if (result.sorted()[i - 1] > result.sorted()[i]) {
            throw new AssertionError("trial " + trial + " order violation at " + i);
        }
    }
    Types.HeapSortResult repeated = core.sort(values);
    if (!Arrays.equals(repeated.sorted(), result.sorted())
        || repeated.comparisons() != result.comparisons()
        || repeated.swaps() != result.swaps()) {
        throw new AssertionError("trial " + trial + " nondeterministic");
    }
}
    }
}
