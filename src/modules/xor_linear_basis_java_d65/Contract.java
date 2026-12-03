package com.igorkan.modules.xor_linear_basis_java_d65;

public interface Contract {
    long maxSubsetXor(long[] values);
    int basisRank(long[] values);
    Types.BasisView summarize(long[] values);
}
