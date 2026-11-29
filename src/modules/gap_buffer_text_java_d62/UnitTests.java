package com.igorkan.modules.gap_buffer_text_java_d62;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core g = new Core();
        g.insert("hello");
        if (g.cursor() != 5 || g.length() != 5 || !g.text().equals("hello")) {
            throw new AssertionError("initial state " + g.snapshot());
        }
        if (g.moveLeft(2) != 2 || g.cursor() != 3) throw new AssertionError("move left");
        g.insert("LL");
        if (!g.text().equals("helLLlo") || g.cursor() != 5) {
            throw new AssertionError("insert at cursor: " + g.text());
        }
        if (g.deleteBack(3) != 3 || !g.text().equals("helo") || g.cursor() != 2) {
            throw new AssertionError("delete: " + g.text());
        }
        if (g.moveRight(1) != 1 || !g.text().equals("helo") || g.cursor() != 3) {
            throw new AssertionError("move right");
        }
        if (g.moveLeft(100) != 3 || g.cursor() != 0 || !g.text().equals("helo")) {
            throw new AssertionError("clamped move left");
        }
        g.insert("AB");
        if (!g.text().equals("ABhelo")) throw new AssertionError("insert at start");
        if (g.deleteBack(0) != 0 || g.deleteBack(100) != 2) throw new AssertionError("delete clamping");
        if (!g.text().equals("helo") || g.cursor() != 0) throw new AssertionError("over-delete");
        if (g.moveRight(100) != 4 || g.cursor() != g.length()) throw new AssertionError("clamped right");
        g.insert("!");
        if (!g.text().equals("helo!")) throw new AssertionError("append");
        Core empty = new Core();
        if (!empty.text().isEmpty() || empty.length() != 0 || empty.deleteBack(5) != 0) {
            throw new AssertionError("empty buffer invariants");
        }
        if (empty.snapshot().length() != 0) throw new AssertionError("empty snapshot");
        Invariants.ensure(true, "unit ok");
    }
}
