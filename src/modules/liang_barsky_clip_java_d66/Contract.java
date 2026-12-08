package com.igorkan.modules.liang_barsky_clip_java_d66;

public interface Contract {
    Types.ClipSegment clip(double xmin, double ymin, double xmax, double ymax,
            Types.ClipPoint start, Types.ClipPoint end);
}
