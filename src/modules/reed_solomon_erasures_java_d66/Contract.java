package com.igorkan.modules.reed_solomon_erasures_java_d66;

public interface Contract {
    int[] encode(Types.RsLayout layout, int[] message);
    int[] decode(Types.RsLayout layout, int[] received, boolean[] erased);
}
