package com.igorkan.modules.liang_barsky_clip_java_d66;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 31415926L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double xmin = (double) ((int) ((seed >>> 1) % 10L) - 5);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double ymin = (double) ((int) ((seed >>> 1) % 10L) - 5);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double w = 1.0 + (double) (int) ((seed >>> 1) % 15L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double h = 1.0 + (double) (int) ((seed >>> 1) % 15L);
        double xmax = xmin + w;
        double ymax = ymin + h;
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double x0 = (double) ((int) ((seed >>> 1) % 40L) - 20);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double y0 = (double) ((int) ((seed >>> 1) % 40L) - 20);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double x1 = (double) ((int) ((seed >>> 1) % 40L) - 20);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double y1 = (double) ((int) ((seed >>> 1) % 40L) - 20);
        double dx = x1 - x0;
        double dy = y1 - y0;
        double lo = 0.0;
        double hi = 1.0;
        boolean feasible = true;
        if (dx == 0.0) {
            if (x0 < xmin || x0 > xmax) {
                feasible = false;
            }
        } else {
            double a = (xmin - x0) / dx;
            double b = (xmax - x0) / dx;
            if (a > b) {
                double t = a;
                a = b;
                b = t;
            }
            if (a > lo) {
                lo = a;
            }
            if (b < hi) {
                hi = b;
            }
            if (lo > hi) {
                feasible = false;
            }
        }
        if (feasible) {
            if (dy == 0.0) {
                if (y0 < ymin || y0 > ymax) {
                    feasible = false;
                }
            } else {
                double a = (ymin - y0) / dy;
                double b = (ymax - y0) / dy;
                if (a > b) {
                    double t = a;
                    a = b;
                    b = t;
                }
                if (a > lo) {
                    lo = a;
                }
                if (b < hi) {
                    hi = b;
                }
                if (lo > hi) {
                    feasible = false;
                }
            }
        }
        Types.ClipSegment got = core.clip(xmin, ymin, xmax, ymax,
            new Types.ClipPoint(x0, y0), new Types.ClipPoint(x1, y1));
        if (feasible != (got != null)) {
            throw new AssertionError("trial " + trial + " feasibility");
        }
        if (got != null) {
            double eps = 1e-6;
            if (Math.abs(got.start().x() - (x0 + lo * dx)) > eps
                    || Math.abs(got.start().y() - (y0 + lo * dy)) > eps
                    || Math.abs(got.end().x() - (x0 + hi * dx)) > eps
                    || Math.abs(got.end().y() - (y0 + hi * dy)) > eps) {
                throw new AssertionError("trial " + trial + " endpoints");
            }
            if (got.start().x() < xmin - eps || got.start().x() > xmax + eps
                    || got.end().x() < xmin - eps || got.end().x() > xmax + eps
                    || got.start().y() < ymin - eps || got.start().y() > ymax + eps
                    || got.end().y() < ymin - eps || got.end().y() > ymax + eps) {
                throw new AssertionError("trial " + trial + " outside rectangle");
            }
        }
    }
    }
}
