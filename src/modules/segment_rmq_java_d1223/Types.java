package com.igorkan.modules.segment_rmq_java_d1223;

public final class Types {
    private Types() {}
    public record RmqWindow(int lo, int hi) {}
}
