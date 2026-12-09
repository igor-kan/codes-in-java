package com.igorkan.modules.base64_rfc4648_java_d68;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    java.nio.charset.Charset ascii = java.nio.charset.StandardCharsets.US_ASCII;
    Types.EncodedText empty = core.encode(new byte[0]);
    if (!empty.value().isEmpty() || empty.padChars() != 0) {
        throw new AssertionError("empty encoding");
    }
    Types.EncodedText one = core.encode("f".getBytes(ascii));
    if (!one.value().equals("Zg==") || one.padChars() != 2) {
        throw new AssertionError("one byte " + one.value());
    }
    Types.EncodedText two = core.encode("fo".getBytes(ascii));
    if (!two.value().equals("Zm8=") || two.padChars() != 1) {
        throw new AssertionError("two bytes " + two.value());
    }
    Types.EncodedText three = core.encode("foo".getBytes(ascii));
    if (!three.value().equals("Zm9v") || three.padChars() != 0) {
        throw new AssertionError("three bytes " + three.value());
    }
    Types.EncodedText six = core.encode("foobar".getBytes(ascii));
    if (!six.value().equals("Zm9vYmFy")) {
        throw new AssertionError("six bytes " + six.value());
    }
    byte[] back = core.decode("Zm9vYmFy");
    String decoded = new String(back, ascii);
    if (!decoded.equals("foobar")) {
        throw new AssertionError("decoded " + decoded);
    }
    if (core.decode("").length != 0 || core.decode("Zg==").length != 1) {
        throw new AssertionError("decode lengths");
    }
        Invariants.ensure(true, "unit ok");
    }
}
