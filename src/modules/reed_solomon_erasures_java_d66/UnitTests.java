package com.igorkan.modules.reed_solomon_erasures_java_d66;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.RsLayout layout = new Types.RsLayout(6, 4);
    int[] message = {5, 17, 33, 200};
    int[] code = core.encode(layout, message);
    if (code.length != 6) {
        throw new AssertionError("codeword length " + code.length);
    }
    for (int i = 0; i < 4; i++) {
        if (code[i] != message[i]) {
            throw new AssertionError("systematic prefix " + i);
        }
    }
    boolean[] erased = {false, true, false, false, false, false};
    int[] recovered = core.decode(layout, code, erased);
    if (recovered == null) {
        throw new AssertionError("decode with one erasure failed");
    }
    for (int i = 0; i < 6; i++) {
        if (recovered[i] != code[i]) {
            throw new AssertionError("recovered symbol " + i);
        }
    }
    int[] tampered = code.clone();
    tampered[5] = (tampered[5] ^ 0x7F) & 0xFF;
    if (core.decode(layout, tampered, erased) != null) {
        throw new AssertionError("inconsistent survivor accepted");
    }
    boolean[] tooMany = {true, true, true, false, false, false};
    if (core.decode(layout, code, tooMany) != null) {
        throw new AssertionError("over-erased word accepted");
    }
    if (core.decode(new Types.RsLayout(4, 5), code, new boolean[0]) != null) {
        throw new AssertionError("invalid layout accepted");
    }
    if (core.encode(new Types.RsLayout(0, 0), message).length != 0) {
        throw new AssertionError("degenerate layout produced symbols");
    }
        Invariants.ensure(true, "unit ok");
    }
}
