package com.igorkan.modules.sutherland_hodgman_java_d67;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 90210L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double x1 = (double) ((int) ((seed >>> 1) % 60L) - 30);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double y1 = (double) ((int) ((seed >>> 1) % 60L) - 30);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double x2 = x1 + 1.0 + (double) (int) ((seed >>> 1) % 30L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double y2 = y1 + 1.0 + (double) (int) ((seed >>> 1) % 30L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double cx1 = (double) ((int) ((seed >>> 1) % 40L) - 20);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double cy1 = (double) ((int) ((seed >>> 1) % 40L) - 20);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double cx2 = cx1 + 1.0 + (double) (int) ((seed >>> 1) % 25L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        double cy2 = cy1 + 1.0 + (double) (int) ((seed >>> 1) % 25L);
        Types.PolyPoint[] poly = {
            new Types.PolyPoint(x1, y1), new Types.PolyPoint(x2, y1),
            new Types.PolyPoint(x2, y2), new Types.PolyPoint(x1, y2),
        };
        Types.PolyResult result = core.clipPolygon(poly, cx1, cy1, cx2, cy2);
        double overlapW = Math.max(0.0, Math.min(x2, cx2) - Math.max(x1, cx1));
        double overlapH = Math.max(0.0, Math.min(y2, cy2) - Math.max(y1, cy1));
        double want = overlapW * overlapH;
        if (!result.inside()) {
            if (want > 1e-9) {
                throw new AssertionError("trial " + trial + " rejected overlap " + want);
            }
            continue;
        }
        if (Math.abs(Core.polygonArea(result.vertices()) - want) > 1e-6) {
            throw new AssertionError("trial " + trial + " area");
        }
        for (Types.PolyPoint p : result.vertices()) {
            if (p.x() < cx1 - 1e-6 || p.x() > cx2 + 1e-6
                    || p.y() < cy1 - 1e-6 || p.y() > cy2 + 1e-6) {
                throw new AssertionError("trial " + trial + " vertex outside");
            }
        }
        Types.PolyResult again = core.clipPolygon(result.vertices(), cx1, cy1, cx2, cy2);
        if (Math.abs(Core.polygonArea(again.vertices()) - Core.polygonArea(result.vertices())) > 1e-6) {
            throw new AssertionError("trial " + trial + " idempotence");
        }
    }
    }
}
