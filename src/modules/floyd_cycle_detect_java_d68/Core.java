package com.igorkan.modules.floyd_cycle_detect_java_d68;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.CycleReport detect(int[] next) {
        int n = next.length;
        if (n == 0) {
            return new Types.CycleReport(false, 0, 0);
        }
        for (int v : next) {
            if (v < 0 || v >= n) {
                return new Types.CycleReport(false, 0, 0);
            }
        }
        int slow = next[0];
        int fast = next[next[0]];
        while (slow != fast) {
            slow = next[slow];
            fast = next[next[fast]];
        }
        int mu = 0;
        slow = 0;
        while (slow != fast) {
            slow = next[slow];
            fast = next[fast];
            mu++;
        }
        int lambda = 1;
        fast = next[slow];
        while (fast != slow) {
            fast = next[fast];
            lambda++;
        }
        return new Types.CycleReport(true, mu, lambda);
    }
}
