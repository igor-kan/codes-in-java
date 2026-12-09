package com.igorkan.modules.run_length_codec_java_d68;

public interface Contract {
    Types.Run[] encode(String text);
    String decode(Types.Run[] runs);
}
