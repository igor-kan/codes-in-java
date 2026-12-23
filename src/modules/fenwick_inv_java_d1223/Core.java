package com.igorkan.modules.fenwick_inv_java_d1223;

import java.util.*;

public final class Core implements Contract {
    private void add(int[] bit, int i) { for (; i < bit.length; i += i & -i) bit[i]++; }
    private long sum(int[] bit, int i) { long s = 0; for (; i > 0; i -= i & -i) s += bit[i]; return s; }
    @Override public long inversions(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        int[] bit = new int[arr.length + 2];
        long inv = 0L;
        for (int i = arr.length - 1; i >= 0; --i) {
            int r = Arrays.binarySearch(sorted, arr[i]) + 1;
            inv += sum(bit, r - 1);
            add(bit, r);
        }
        return inv;
    }
}
