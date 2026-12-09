package com.igorkan.modules.base64_rfc4648_java_d68;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 990011L;
    for (int trial = 0; trial < 250; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int length = (int) ((seed >>> 1) % 40L);
        byte[] data = new byte[length];
        for (int i = 0; i < length; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            data[i] = (byte) (seed >>> 33);
        }
        Types.EncodedText encoded = core.encode(data);
        String reference = java.util.Base64.getEncoder().encodeToString(data);
        if (!encoded.value().equals(reference)) {
            throw new AssertionError("trial " + trial + " reference mismatch");
        }
        if (encoded.value().length() % 4 != 0) {
            throw new AssertionError("trial " + trial + " length not quad");
        }
        int wantPad = (3 - length % 3) % 3;
        if (encoded.padChars() != wantPad) {
            throw new AssertionError("trial " + trial + " pad " + encoded.padChars());
        }
        byte[] back = core.decode(encoded.value());
        if (back.length != data.length) {
            throw new AssertionError("trial " + trial + " decode length");
        }
        for (int i = 0; i < data.length; i++) {
            if (back[i] != data[i]) {
                throw new AssertionError("trial " + trial + " byte " + i);
            }
        }
    }
    }
}
