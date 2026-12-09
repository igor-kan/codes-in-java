package com.igorkan.modules.crc32_ieee_java_d68;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.Checksum compute(byte[] data) {
        int crc = 0xFFFFFFFF;
        if (data != null) {
            for (byte b : data) {
                crc ^= (b & 0xFF);
                for (int k = 0; k < 8; k++) {
                    if ((crc & 1) != 0) {
                        crc = (crc >>> 1) ^ 0xEDB88320;
                    } else {
                        crc = crc >>> 1;
                    }
                }
            }
        }
        return new Types.Checksum(crc ^ 0xFFFFFFFF);
    }
}
