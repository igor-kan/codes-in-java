package com.igorkan.modules.mo_offline_distinct_java_d65;

import java.util.*;

public final class Core implements Contract {
    private static int addValue(Map<Integer, Integer> frequency, int value) {
        int count = frequency.getOrDefault(value, 0);
        frequency.put(value, count + 1);
        return count == 0 ? 1 : 0;
    }

    private static int removeValue(Map<Integer, Integer> frequency, int value) {
        int count = frequency.getOrDefault(value, 0);
        if (count <= 1) {
            frequency.remove(value);
            return -1;
        }
        frequency.put(value, count - 1);
        return 0;
    }

    @Override
    public Types.QueryResult[] distinctCounts(int[] values, Types.RangeQuery[] queries) {
        if (values == null) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "values required");
        }
        int n = values.length;
        int m = queries == null ? 0 : queries.length;
        Types.QueryResult[] out = new Types.QueryResult[m];
        if (m == 0) {
            return out;
        }
        int block = Math.max(1, (int) Math.sqrt(Math.max(1, n)));
        Integer[] order = new Integer[m];
        for (int i = 0; i < m; i++) {
            Types.RangeQuery query = queries[i];
            if (query == null || query.left() < 0 || query.right() < query.left() || query.right() >= n) {
                throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "query out of bounds");
            }
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> {
            int blockA = queries[a].left() / block;
            int blockB = queries[b].left() / block;
            if (blockA != blockB) {
                return Integer.compare(blockA, blockB);
            }
            if ((blockA & 1) == 0) {
                return Integer.compare(queries[a].right(), queries[b].right());
            }
            return Integer.compare(queries[b].right(), queries[a].right());
        });
        Map<Integer, Integer> frequency = new HashMap<>();
        int currentLeft = 0;
        int currentRight = -1;
        int distinct = 0;
        for (int index : order) {
            int left = queries[index].left();
            int right = queries[index].right();
            while (currentLeft > left) {
                currentLeft--;
                distinct += addValue(frequency, values[currentLeft]);
            }
            while (currentRight < right) {
                currentRight++;
                distinct += addValue(frequency, values[currentRight]);
            }
            while (currentLeft < left) {
                distinct += removeValue(frequency, values[currentLeft]);
                currentLeft++;
            }
            while (currentRight > right) {
                distinct += removeValue(frequency, values[currentRight]);
                currentRight--;
            }
            out[index] = new Types.QueryResult(left, right, distinct);
        }
        return out;
    }
}
