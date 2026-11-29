package com.igorkan.modules.tdigest_quantile_java_d62;

public interface Contract {
    void add(double x);
    double quantile(double q);
    long count();
    double min();
    double max();
}
