package com.igorkan.modules.reservoir_sampling_java_d64;

public final class Types {
    private Types() {}
    public record SampleAudit(int[] indices, int reservoirSize) {}
}
