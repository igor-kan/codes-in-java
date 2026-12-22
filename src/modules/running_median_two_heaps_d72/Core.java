package com.igorkan.modules.running_median_two_heaps_d72;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.MedianSeries runningMedians(int[] values) {
        int n = values.length;
        double[] medians = new double[n];
        PriorityQueue<Integer> lower = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> upper = new PriorityQueue<>();
        int size = 0;
        for (int i = 0; i < n; i++) {
            int value = values[i];
            if (lower.isEmpty() || value <= lower.peek()) {
                lower.add(value);
            } else {
                upper.add(value);
            }
            if (lower.size() > upper.size() + 1) {
                upper.add(lower.poll());
            } else if (upper.size() > lower.size()) {
                lower.add(upper.poll());
            }
            size++;
            if ((size & 1) == 1) {
                medians[i] = (double) lower.peek();
            } else {
                long pairSum = (long) lower.peek() + (long) upper.peek();
                medians[i] = pairSum / 2.0;
            }
        }
        return new Types.MedianSeries(medians);
    }
}
