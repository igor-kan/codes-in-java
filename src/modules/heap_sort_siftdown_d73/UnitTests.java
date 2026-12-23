package com.igorkan.modules.heap_sort_siftdown_d73;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
long[] input = {4, 10, 3, 5, 1};
Types.HeapSortResult result = core.sort(input);
if (!Arrays.equals(result.sorted(), new long[]{1, 3, 4, 5, 10})) {
    throw new AssertionError("sorted values " + Arrays.toString(result.sorted()));
}
if (input[0] != 4 || input[1] != 10 || input[3] != 5) {
    throw new AssertionError("input mutated " + Arrays.toString(input));
}
if (result.comparisons() <= 0 || result.swaps() <= 0) {
    throw new AssertionError("counters comparisons=" + result.comparisons()
        + " swaps=" + result.swaps());
}
Types.HeapSortResult empty = core.sort(new long[0]);
if (empty.sorted().length != 0 || empty.comparisons() != 0 || empty.swaps() != 0) {
    throw new AssertionError("empty sort " + Arrays.toString(empty.sorted()));
}
Types.HeapSortResult single = core.sort(new long[]{7});
if (!Arrays.equals(single.sorted(), new long[]{7})
    || single.comparisons() != 0 || single.swaps() != 0) {
    throw new AssertionError("single sort " + Arrays.toString(single.sorted()));
}
Types.HeapSortResult sorted = core.sort(new long[]{1, 2, 3, 4});
if (!Arrays.equals(sorted.sorted(), new long[]{1, 2, 3, 4})
    || sorted.comparisons() <= 0 || sorted.swaps() <= 0) {
    throw new AssertionError("already sorted " + Arrays.toString(sorted.sorted()));
}
Types.HeapSortResult reverse = core.sort(new long[]{5, 4, 3, 2, 1});
if (!Arrays.equals(reverse.sorted(), new long[]{1, 2, 3, 4, 5})) {
    throw new AssertionError("reverse sort " + Arrays.toString(reverse.sorted()));
}
Types.HeapSortResult duplicates = core.sort(new long[]{3, 1, 3, 1, 2});
if (!Arrays.equals(duplicates.sorted(), new long[]{1, 1, 2, 3, 3})) {
    throw new AssertionError("duplicate sort " + Arrays.toString(duplicates.sorted()));
}
Types.HeapSortResult negatives = core.sort(new long[]{-2, -7, 0, 3, -1});
if (!Arrays.equals(negatives.sorted(), new long[]{-7, -2, -1, 0, 3})) {
    throw new AssertionError("negative sort " + Arrays.toString(negatives.sorted()));
}
Types.HeapSortResult extreme = core.sort(new long[]{
    Long.MIN_VALUE, Long.MAX_VALUE, 0
});
if (!Arrays.equals(extreme.sorted(), new long[]{
    Long.MIN_VALUE, 0, Long.MAX_VALUE
})) {
    throw new AssertionError("extreme sort " + Arrays.toString(extreme.sorted()));
}
Types.HeapSortResult nullInput = core.sort(null);
if (nullInput.sorted().length != 0 || nullInput.comparisons() != 0 || nullInput.swaps() != 0) {
    throw new AssertionError("null sort");
}
Types.HeapSortResult repeated = core.sort(input);
if (!Arrays.equals(repeated.sorted(), result.sorted())
    || repeated.comparisons() != result.comparisons()
    || repeated.swaps() != result.swaps()) {
    throw new AssertionError("nondeterministic sort");
}
        Invariants.ensure(true, "unit ok");
    }
}
