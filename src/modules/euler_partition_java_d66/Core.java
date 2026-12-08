package com.igorkan.modules.euler_partition_java_d66;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.PartitionTable table(int n) {
        if (n < 0) {
            return new Types.PartitionTable(new long[0]);
        }
        long[] values = new long[n + 1];
        values[0] = 1L;
        for (int i = 1; i <= n; i++) {
            long total = 0L;
            for (int k = 1; ; k++) {
                int generalized = k * (3 * k - 1) / 2;
                if (generalized > i) {
                    break;
                }
                long sign = (k % 2 == 0) ? -1L : 1L;
                total += sign * values[i - generalized];
                int second = k * (3 * k + 1) / 2;
                if (second <= i) {
                    total += sign * values[i - second];
                }
            }
            values[i] = total;
        }
        return new Types.PartitionTable(values);
    }

    @Override
    public long count(int n) {
        if (n < 0) {
            return 0L;
        }
        return table(n).values()[n];
    }

    @Override
    public long distinctCount(int n) {
        if (n < 0) {
            return 0L;
        }
        long[] values = new long[n + 1];
        values[0] = 1L;
        for (int part = 1; part <= n; part++) {
            for (int sum = n; sum >= part; sum--) {
                values[sum] += values[sum - part];
            }
        }
        return values[n];
    }
}
