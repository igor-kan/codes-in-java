package com.igorkan.modules.base64_rfc4648_java_d68;

public interface Contract {
    Types.EncodedText encode(byte[] data);
    byte[] decode(String text);
}
