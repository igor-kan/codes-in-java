package com.igorkan.modules.liang_barsky_clip_java_d66;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    double xmin = 0.0;
    double ymin = 0.0;
    double xmax = 100.0;
    double ymax = 100.0;
    double[][] segments = new double[64][4];
    for (int i = 0; i < 64; i++) {
        double t = i;
        segments[i][0] = -20 + t;
        segments[i][1] = -30 + t * 0.5;
        segments[i][2] = 140 - t;
        segments[i][3] = 160 - t * 0.25;
    }
    for (int rep = 0; rep < 500; rep++) {
        double[] s = segments[rep % 64];
        Types.ClipSegment c = core.clip(xmin, ymin, xmax, ymax,
            new Types.ClipPoint(s[0], s[1]), new Types.ClipPoint(s[2], s[3]));
        if (c != null) {
            sink += (long) (c.start().x() + c.end().y());
        }
    }
        long ns = System.nanoTime() - t0;
        System.out.println("liang_barsky_clip_java_d66 ns=" + ns + " sink=" + sink);
    }
}
