package com.igorkan.modules.euler_partition_java_d66;

public interface Contract {
    long count(int n);
    long distinctCount(int n);
    Types.PartitionTable table(int n);
}
