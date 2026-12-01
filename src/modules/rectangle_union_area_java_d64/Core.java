package com.igorkan.modules.rectangle_union_area_java_d64;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.UnionArea unionArea(java.util.List<Types.Rect> rectangles) {
        if (rectangles == null) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "rectangle list required");
        }
        if (rectangles.isEmpty()) {
            return new Types.UnionArea(0L, 0);
        }
        java.util.TreeSet<Long> yValues = new java.util.TreeSet<>();
        for (Types.Rect rectangle : rectangles) {
            if (rectangle == null || rectangle.x1() >= rectangle.x2() || rectangle.y1() >= rectangle.y2()) {
                throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "invalid rectangle");
            }
            yValues.add((long) rectangle.y1());
            yValues.add((long) rectangle.y2());
        }
        long[] ys = new long[yValues.size()];
        int cursor = 0;
        for (long value : yValues) {
            ys[cursor] = value;
            cursor++;
        }
        java.util.Map<Long, Integer> indexOf = new java.util.HashMap<>();
        for (int i = 0; i < ys.length; i++) {
            indexOf.put(ys[i], i);
        }
        int segments = ys.length - 1;
        long[][] events = new long[rectangles.size() * 2][];
        int eventCount = 0;
        for (Types.Rect rectangle : rectangles) {
            int low = indexOf.get((long) rectangle.y1());
            int high = indexOf.get((long) rectangle.y2());
            events[eventCount] = new long[] {rectangle.x1(), 1L, low, high};
            eventCount++;
            events[eventCount] = new long[] {rectangle.x2(), -1L, low, high};
            eventCount++;
        }
        java.util.Arrays.sort(events, (a, b) -> Long.compare(a[0], b[0]));
        int[] cover = new int[segments];
        long area = 0L;
        long previousX = events[0][0];
        int event = 0;
        while (event < events.length) {
            long x = events[event][0];
            long covered = 0L;
            for (int segment = 0; segment < segments; segment++) {
                if (cover[segment] > 0) {
                    covered += ys[segment + 1] - ys[segment];
                }
            }
            area += covered * (x - previousX);
            while (event < events.length && events[event][0] == x) {
                int low = (int) events[event][2];
                int high = (int) events[event][3];
                int delta = (int) events[event][1];
                for (int segment = low; segment < high; segment++) {
                    cover[segment] += delta;
                }
                event++;
            }
            previousX = x;
        }
        return new Types.UnionArea(area, rectangles.size());
    }
}
