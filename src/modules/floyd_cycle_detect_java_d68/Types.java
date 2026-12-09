package com.igorkan.modules.floyd_cycle_detect_java_d68;

public final class Types {
    private Types() {}
    public record CycleReport(boolean hasCycle, int mu, int lambda) {}
}
