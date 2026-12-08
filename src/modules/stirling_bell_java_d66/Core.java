package com.igorkan.modules.stirling_bell_java_d66;

import java.util.*;

public final class Core implements Contract {
    @Override
    public long secondKind(int n, int k) {
        if (n < 0 || k < 0 || k > n) {
            return 0L;
        }
        if (n == 0 && k == 0) {
            return 1L;
        }
        if (k == 0) {
            return 0L;
        }
        long[] row = new long[k + 1];
        row[0] = 1L;
        for (int i = 1; i <= n; i++) {
            for (int j = k; j >= 1; j--) {
                row[j] = (long) j * row[j] + row[j - 1];
            }
            row[0] = 0L;
        }
        return row[k];
    }

    @Override
    public long firstKind(int n, int k) {
        if (n < 0 || k < 0 || k > n) {
            return 0L;
        }
        if (n == 0 && k == 0) {
            return 1L;
        }
        if (k == 0) {
            return 0L;
        }
        long[] row = new long[k + 1];
        row[0] = 1L;
        for (int i = 1; i <= n; i++) {
            for (int j = k; j >= 1; j--) {
                row[j] = row[j - 1] + (long) (i - 1) * row[j];
            }
            row[0] = 0L;
        }
        return row[k];
    }

    @Override
    public long bell(int n) {
        if (n < 0) {
            return 0L;
        }
        long total = 0L;
        for (int k = 0; k <= n; k++) {
            total += secondKind(n, k);
        }
        return total;
    }

    @Override
    public Types.StirlingTriangle triangle(int n) {
        if (n < 0) {
            return new Types.StirlingTriangle(new long[0][]);
        }
        long[][] rows = new long[n + 1][];
        for (int i = 0; i <= n; i++) {
            long[] row = new long[i + 1];
            for (int k = 0; k <= i; k++) {
                row[k] = secondKind(i, k);
            }
            rows[i] = row;
        }
        return new Types.StirlingTriangle(rows);
    }
}
