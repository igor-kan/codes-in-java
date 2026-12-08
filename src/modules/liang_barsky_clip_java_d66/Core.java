package com.igorkan.modules.liang_barsky_clip_java_d66;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.ClipSegment clip(double xmin, double ymin, double xmax, double ymax,
            Types.ClipPoint p0, Types.ClipPoint p1) {
        if (xmin > xmax || ymin > ymax) {
            return null;
        }
        double dx = p1.x() - p0.x();
        double dy = p1.y() - p0.y();
        double[] p = {-dx, dx, -dy, dy};
        double[] q = {p0.x() - xmin, xmax - p0.x(), p0.y() - ymin, ymax - p0.y()};
        double t0 = 0.0;
        double t1 = 1.0;
        for (int i = 0; i < 4; i++) {
            if (p[i] == 0.0) {
                if (q[i] < 0.0) {
                    return null;
                }
                continue;
            }
            double r = q[i] / p[i];
            if (p[i] < 0.0) {
                if (r > t1) {
                    return null;
                }
                if (r > t0) {
                    t0 = r;
                }
            } else {
                if (r < t0) {
                    return null;
                }
                if (r < t1) {
                    t1 = r;
                }
            }
        }
        return new Types.ClipSegment(
            new Types.ClipPoint(p0.x() + t0 * dx, p0.y() + t0 * dy),
            new Types.ClipPoint(p0.x() + t1 * dx, p0.y() + t1 * dy)
        );
    }
}
