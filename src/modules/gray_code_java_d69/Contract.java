package com.igorkan.modules.gray_code_java_d69;

public interface Contract {
    long grayEncode(long value);
    long grayDecode(long code);
    Types.GraySequence buildGraySequence(int bits);
}
