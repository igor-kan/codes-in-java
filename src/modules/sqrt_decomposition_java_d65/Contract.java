package com.igorkan.modules.sqrt_decomposition_java_d65;

public interface Contract {
    Types.SqrtArray build(int[] data);
    void rangeAdd(Types.SqrtArray array, int left, int right, long delta);
    long rangeSum(Types.SqrtArray array, int left, int right);
}
