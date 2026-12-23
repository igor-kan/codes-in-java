package com.igorkan.modules.segment_rmq_java_d1223;

import java.util.*;

public final class Core implements Contract {
    private int sz = 1;
    private long[] tree = new long[2];
    @Override public void init(long[] a) {
        sz = 1; while (sz < a.length) sz <<= 1;
        tree = new long[2 * sz];
        Arrays.fill(tree, Long.MAX_VALUE);
        System.arraycopy(a, 0, tree, sz, a.length);
        for (int i = sz - 1; i >= 1; --i) tree[i] = Math.min(tree[i << 1], tree[(i << 1) | 1]);
    }
    @Override public void update(int idx, long val) {
        int i = sz + idx;
        tree[i] = val;
        for (i >>= 1; i >= 1; i >>= 1) tree[i] = Math.min(tree[i << 1], tree[(i << 1) | 1]);
    }
    @Override public long queryMin(int l, int r) {
        long res = Long.MAX_VALUE;
        for (int L = l + sz, R = r + sz; L < R; L >>= 1, R >>= 1) {
            if ((L & 1) == 1) res = Math.min(res, tree[L++]);
            if ((R & 1) == 1) res = Math.min(res, tree[--R]);
        }
        return res;
    }
}
