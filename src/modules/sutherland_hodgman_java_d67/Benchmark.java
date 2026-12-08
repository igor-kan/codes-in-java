package com.igorkan.modules.sutherland_hodgman_java_d67;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    Types.PolyPoint[] polygon = {
        new Types.PolyPoint(-20.0, -20.0), new Types.PolyPoint(120.0, -20.0),
        new Types.PolyPoint(120.0, 120.0), new Types.PolyPoint(-20.0, 120.0),
    };
    for (int rep = 0; rep < 500; rep++) {
        Types.PolyResult res = core.clipPolygon(polygon, 10.0, 10.0, 90.0, 90.0);
        if (res.inside()) {
            sink += res.vertices().length;
        }
    }
        long ns = System.nanoTime() - t0;
        System.out.println("sutherland_hodgman_java_d67 ns=" + ns + " sink=" + sink);
    }
}
