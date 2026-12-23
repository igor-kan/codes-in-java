package com.igorkan.modules.segment_rmq_java_d1223;

public interface Contract {
    void init(long[] a); void update(int idx, long val); long queryMin(int l, int r);
}
