package com.igorkan.modules.rectangle_union_area_java_d64;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        java.util.List<Types.Rect> rectangles = new java.util.ArrayList<>();
        for (int i = 0; i < 64; i++) {
            int x = i % 8;
            int y = i / 8;
            rectangles.add(new Types.Rect(x, y, x + 3, y + 3));
        }
        Core core = new Core();
        for (int it = 0; it < 300; it++) {
            sink += core.unionArea(rectangles).area();
        }
        long ns = System.nanoTime() - t0;
        System.out.println("rectangle_union_area_java_d64 ns=" + ns + " sink=" + sink);
    }
}
