package com.igorkan.modules.heap_sort_siftdown_d73;

public final class Types {
    private Types() {}
    public record HeapSortResult(long[] sorted, long comparisons, long swaps) {}
}
