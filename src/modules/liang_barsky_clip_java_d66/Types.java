package com.igorkan.modules.liang_barsky_clip_java_d66;

public final class Types {
    private Types() {}
    public record ClipPoint(double x, double y) {}
    public record ClipSegment(ClipPoint start, ClipPoint end) {}
}
