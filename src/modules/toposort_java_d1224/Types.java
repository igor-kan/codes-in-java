package com.igorkan.modules.toposort_java_d1224;

public final class Types {
    private Types() {}
    public record TopoResult(boolean acyclic, int count) {}
}
