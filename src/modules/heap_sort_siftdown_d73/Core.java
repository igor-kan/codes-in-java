package com.igorkan.modules.heap_sort_siftdown_d73;

import java.util.*;

public final class Core implements Contract {
    private void siftDown(long[] heap, int root, int end, long[] counters) {
    while (true) {
        int left = root * 2 + 1;
        if (left > end) {
            break;
        }
        int right = left + 1;
        int largest = root;
        counters[0]++;
        if (heap[left] > heap[largest]) {
            largest = left;
        }
        if (right <= end) {
            counters[0]++;
            if (heap[right] > heap[largest]) {
                largest = right;
            }
        }
        if (largest == root) {
            break;
        }
        long temporary = heap[root];
        heap[root] = heap[largest];
        heap[largest] = temporary;
        counters[1]++;
        root = largest;
    }
}

@Override
public Types.HeapSortResult sort(long[] values) {
    long[] heap = values == null ? new long[0] : values.clone();
    int size = heap.length;
    long[] counters = new long[2];
    if (size < 2) {
        return new Types.HeapSortResult(heap, 0L, 0L);
    }
    for (int index = size / 2 - 1; index >= 0; index--) {
        siftDown(heap, index, size - 1, counters);
    }
    for (int end = size - 1; end > 0; end--) {
        long temporary = heap[0];
        heap[0] = heap[end];
        heap[end] = temporary;
        counters[1]++;
        siftDown(heap, 0, end - 1, counters);
    }
    return new Types.HeapSortResult(heap, counters[0], counters[1]);
}
}
