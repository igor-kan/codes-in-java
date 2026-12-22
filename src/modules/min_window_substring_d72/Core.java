package com.igorkan.modules.min_window_substring_d72;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.WindowResult minWindow(String source, String target) {
        if (target.isEmpty()) {
            return new Types.WindowResult("", 0, 0);
        }
        if (source.length() < target.length()) {
            return new Types.WindowResult("", -1, 0);
        }
        int[] need = new int[256];
        int[] have = new int[256];
        int required = 0;
        for (int i = 0; i < target.length(); i++) {
            char ch = target.charAt(i);
            if (need[ch] == 0) {
                required++;
            }
            need[ch]++;
        }
        int formed = 0;
        int left = 0;
        int bestStart = -1;
        int bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < source.length(); right++) {
            char ch = source.charAt(right);
            have[ch]++;
            if (need[ch] > 0 && have[ch] == need[ch]) {
                formed++;
            }
            while (formed == required) {
                int length = right - left + 1;
                if (length < bestLength) {
                    bestLength = length;
                    bestStart = left;
                }
                char leftChar = source.charAt(left);
                have[leftChar]--;
                if (need[leftChar] > 0 && have[leftChar] < need[leftChar]) {
                    formed--;
                }
                left++;
            }
        }
        if (bestStart < 0) {
            return new Types.WindowResult("", -1, 0);
        }
        return new Types.WindowResult(
            source.substring(bestStart, bestStart + bestLength),
            bestStart,
            bestLength
        );
    }
}
