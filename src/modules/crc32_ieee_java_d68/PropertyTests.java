package com.igorkan.modules.crc32_ieee_java_d68;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    int[] table = new int[256];
    for (int i = 0; i < 256; i++) {
        int c = i;
        for (int k = 0; k < 8; k++) {
            c = ((c & 1) != 0) ? (0xEDB88320 ^ (c >>> 1)) : (c >>> 1);
        }
        table[i] = c;
    }
    long seed = 1357911L;
    for (int trial = 0; trial < 250; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int length = (int) ((seed >>> 1) % 64L);
        byte[] data = new byte[length];
        for (int i = 0; i < length; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            data[i] = (byte) (seed >>> 37);
        }
        int reference = 0xFFFFFFFF;
        for (byte b : data) {
            reference = table[(reference ^ b) & 0xFF] ^ (reference >>> 8);
        }
        reference ^= 0xFFFFFFFF;
        if (core.compute(data).value() != reference) {
            throw new AssertionError("trial " + trial + " table mismatch");
        }
    }
    }
}
