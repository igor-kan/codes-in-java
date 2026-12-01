package com.igorkan.modules.rectangle_union_area_java_d64;

public final class Types {
    private Types() {}
    public record Rect(int x1, int y1, int x2, int y2) {}

    public record UnionArea(long area, int rectangles) {}
}
