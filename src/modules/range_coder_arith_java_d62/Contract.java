package com.igorkan.modules.range_coder_arith_java_d62;

public interface Contract {
    byte[] encode(byte[] data);
    byte[] decode(byte[] data);
}
