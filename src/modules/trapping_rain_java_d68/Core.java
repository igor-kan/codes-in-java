package com.igorkan.modules.trapping_rain_java_d68;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.TrapReport trapped(int[] heights) {
        if (heights == null || heights.length == 0) {
            return new Types.TrapReport(0L, 0);
        }
        int left = 0;
        int right = heights.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        long total = 0L;
        while (left < right) {
            if (heights[left] <= heights[right]) {
                int h = Math.max(0, heights[left]);
                if (h >= leftMax) {
                    leftMax = h;
                } else {
                    total += leftMax - h;
                }
                left++;
            } else {
                int h = Math.max(0, heights[right]);
                if (h >= rightMax) {
                    rightMax = h;
                } else {
                    total += rightMax - h;
                }
                right--;
            }
        }
        return new Types.TrapReport(total, heights.length);
    }
}
