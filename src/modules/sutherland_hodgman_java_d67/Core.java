package com.igorkan.modules.sutherland_hodgman_java_d67;

import java.util.*;

public final class Core implements Contract {
    private static Types.PolyPoint intersection(Types.PolyPoint p, Types.PolyPoint q,
            double a, double b, double c) {
        double denom = a * (q.x() - p.x()) + b * (q.y() - p.y());
        if (denom == 0.0) {
            return p;
        }
        double t = (c - (a * p.x() + b * p.y())) / denom;
        return new Types.PolyPoint(p.x() + t * (q.x() - p.x()), p.y() + t * (q.y() - p.y()));
    }

    private static List<Types.PolyPoint> clipAgainst(List<Types.PolyPoint> poly,
            double a, double b, double c) {
        if (poly.isEmpty()) {
            return new ArrayList<>();
        }
        List<Types.PolyPoint> out = new ArrayList<>(poly.size() + 4);
        Types.PolyPoint prev = poly.get(poly.size() - 1);
        boolean prevInside = a * prev.x() + b * prev.y() <= c;
        for (Types.PolyPoint cur : poly) {
            boolean curInside = a * cur.x() + b * cur.y() <= c;
            if (curInside) {
                if (!prevInside) {
                    out.add(intersection(prev, cur, a, b, c));
                }
                out.add(cur);
            } else if (prevInside) {
                out.add(intersection(prev, cur, a, b, c));
            }
            prev = cur;
            prevInside = curInside;
        }
        return out;
    }

    public static double polygonArea(Types.PolyPoint[] poly) {
        if (poly == null || poly.length < 3) {
            return 0.0;
        }
        double s = 0.0;
        for (int i = 0; i < poly.length; i++) {
            Types.PolyPoint a = poly[i];
            Types.PolyPoint b = poly[(i + 1) % poly.length];
            s += a.x() * b.y() - b.x() * a.y();
        }
        return Math.abs(s) / 2.0;
    }

    @Override
    public Types.PolyResult clipPolygon(Types.PolyPoint[] polygon, double xmin, double ymin,
            double xmax, double ymax) {
        if (polygon == null || polygon.length == 0 || xmin > xmax || ymin > ymax) {
            return new Types.PolyResult(new Types.PolyPoint[0], false);
        }
        List<Types.PolyPoint> current = new ArrayList<>(Arrays.asList(polygon));
        double[][] planes = {
            {-1.0, 0.0, -xmin},
            {1.0, 0.0, xmax},
            {0.0, -1.0, -ymin},
            {0.0, 1.0, ymax},
        };
        for (double[] plane : planes) {
            current = clipAgainst(current, plane[0], plane[1], plane[2]);
            if (current.isEmpty()) {
                return new Types.PolyResult(new Types.PolyPoint[0], false);
            }
        }
        return new Types.PolyResult(current.toArray(new Types.PolyPoint[0]), true);
    }
}
