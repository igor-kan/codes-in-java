package com.igorkan.modules.cycle_sort_java_d67;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.SortStats sort(long[] values) {
        int n = values.length;
        int writes = 0;
        int cycles = 0;
        for (int start = 0; start < n - 1; start++) {
            long item = values[start];
            int pos = start;
            for (int k = start + 1; k < n; k++) {
                if (values[k] < item) {
                    pos++;
                }
            }
            if (pos == start) {
                continue;
            }
            while (item == values[pos]) {
                pos++;
            }
            if (pos != start) {
                long displaced = values[pos];
                values[pos] = item;
                item = displaced;
                writes++;
            }
            while (pos != start) {
                pos = start;
                for (int k = start + 1; k < n; k++) {
                    if (values[k] < item) {
                        pos++;
                    }
                }
                while (item == values[pos]) {
                    pos++;
                }
                long displaced = values[pos];
                values[pos] = item;
                item = displaced;
                writes++;
            }
            cycles++;
        }
        return new Types.SortStats(writes, cycles);
    }
}
