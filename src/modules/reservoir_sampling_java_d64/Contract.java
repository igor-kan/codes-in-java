package com.igorkan.modules.reservoir_sampling_java_d64;

public interface Contract {
    Types.SampleAudit sample(int streamSize, int k, long seed);
}
