package com.igorkan.modules.sutherland_hodgman_java_d67;

public interface Contract {
    Types.PolyResult clipPolygon(Types.PolyPoint[] polygon, double xmin, double ymin,
            double xmax, double ymax);
}
