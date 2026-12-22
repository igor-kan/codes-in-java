package com.igorkan.modules.max_sum_submatrix_d72;

public final class Types {
    private Types() {}
    public record SubmatrixResult(long maxSum, int top, int left, int bottom, int right) {}
}
