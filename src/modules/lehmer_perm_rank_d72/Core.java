package com.igorkan.modules.lehmer_perm_rank_d72;

import java.util.*;

public final class Core implements Contract {
    private static long[] factorialTable(int n) {
        long[] fact = new long[n + 1];
        fact[0] = 1L;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * (long) i;
        }
        return fact;
    }

    private static void fenwickAdd(int[] tree, int index, int delta) {
        int n = tree.length - 1;
        for (int i = index; i <= n; i += i & -i) {
            tree[i] += delta;
        }
    }

    private static int fenwickSum(int[] tree, int index) {
        int total = 0;
        for (int i = index; i > 0; i -= i & -i) {
            total += tree[i];
        }
        return total;
    }

    private static int fenwickKth(int[] tree, int n, int order) {
        int idx = 0;
        int remaining = order;
        int bit = Integer.highestOneBit(n);
        while (bit > 0) {
            int next = idx + bit;
            if (next <= n && tree[next] < remaining) {
                idx = next;
                remaining -= tree[next];
            }
            bit >>= 1;
        }
        return idx + 1;
    }

    @Override
    public Types.PermCode unrank(int n, long rank) {
        if (n <= 0) {
            return new Types.PermCode(new int[0], 0L);
        }
        long[] fact = factorialTable(n);
        long total = fact[n];
        long normalized = rank % total;
        if (normalized < 0L) {
            normalized += total;
        }
        int[] tree = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            fenwickAdd(tree, i, 1);
        }
        int[] permutation = new int[n];
        long code = normalized;
        for (int pos = 0; pos < n; pos++) {
            long block = fact[n - 1 - pos];
            int orderIndex = (int) (code / block);
            code %= block;
            int value = fenwickKth(tree, n, orderIndex + 1);
            permutation[pos] = value;
            fenwickAdd(tree, value, -1);
        }
        return new Types.PermCode(permutation, normalized);
    }

    @Override
    public long rankOf(int[] permutation) {
        int n = permutation.length;
        if (n == 0) {
            return 0L;
        }
        long[] fact = factorialTable(n);
        int[] tree = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            fenwickAdd(tree, i, 1);
        }
        long rank = 0L;
        for (int pos = 0; pos < n; pos++) {
            int value = permutation[pos];
            int smallerRemaining = fenwickSum(tree, value - 1);
            rank += (long) smallerRemaining * fact[n - 1 - pos];
            fenwickAdd(tree, value, -1);
        }
        return rank;
    }
}
