package com.igorkan.modules.lis_patience_java_d1223;

import java.util.*;

public final class Core implements Contract {
    @Override public int lisLength(int[] nums) {
        int[] tails = new int[nums.length];
        int len = 0;
        for (int x : nums) {
            int pos = Arrays.binarySearch(tails, 0, len, x);
            if (pos < 0) pos = -(pos + 1);
            tails[pos] = x;
            if (pos == len) len++;
        }
        return len;
    }
}
