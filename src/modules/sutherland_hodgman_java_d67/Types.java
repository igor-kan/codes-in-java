package com.igorkan.modules.sutherland_hodgman_java_d67;

public final class Types {
    private Types() {}
    public record PolyPoint(double x, double y) {}
    public record PolyResult(PolyPoint[] vertices, boolean inside) {}
}
