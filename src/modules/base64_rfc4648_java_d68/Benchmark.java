package com.igorkan.modules.base64_rfc4648_java_d68;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    byte[] data = new byte[3072];
    for (int i = 0; i < data.length; i++) {
        data[i] = (byte) (i * 31);
    }
    for (int rep = 0; rep < 400; rep++) {
        Types.EncodedText encoded = core.encode(data);
        sink += encoded.value().length() + core.decode(encoded.value()).length;
    }
        long ns = System.nanoTime() - t0;
        System.out.println("base64_rfc4648_java_d68 ns=" + ns + " sink=" + sink);
    }
}
