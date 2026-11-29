package com.igorkan.modules.gap_buffer_text_java_d62;

import java.util.*;

public final class Core implements Contract {
    private byte[] buf;
    private int gapStart;
    private int gapEnd;

    public Core() {
        buf = new byte[8];
        gapEnd = buf.length;
    }

    private void reserve(int extra) {
        if (gapEnd - gapStart >= extra) {
            return;
        }
        int textLength = gapStart + (buf.length - gapEnd);
        int newCapacity = buf.length * 2;
        if (newCapacity < textLength + extra + 8) {
            newCapacity = textLength + extra + 8;
        }
        byte[] next = new byte[newCapacity];
        System.arraycopy(buf, 0, next, 0, gapStart);
        int suffix = buf.length - gapEnd;
        System.arraycopy(buf, gapEnd, next, newCapacity - suffix, suffix);
        buf = next;
        gapEnd = newCapacity - suffix;
    }

    @Override
    public void insert(String text) {
        if (text == null || text.isEmpty()) {
            return;
        }
        byte[] bytes = text.getBytes(java.nio.charset.StandardCharsets.US_ASCII);
        reserve(bytes.length);
        System.arraycopy(bytes, 0, buf, gapStart, bytes.length);
        gapStart += bytes.length;
    }

    @Override
    public int deleteBack(int n) {
        int amount = Math.max(n, 0);
        if (amount > gapStart) {
            amount = gapStart;
        }
        for (int i = gapStart - amount; i < gapStart; i++) {
            buf[i] = 0;
        }
        gapStart -= amount;
        return amount;
    }

    @Override
    public int moveLeft(int n) {
        int amount = Math.max(n, 0);
        if (amount > gapStart) {
            amount = gapStart;
        }
        for (int i = 0; i < amount; i++) {
            gapStart--;
            gapEnd--;
            buf[gapEnd] = buf[gapStart];
        }
        return amount;
    }

    @Override
    public int moveRight(int n) {
        int amount = Math.max(n, 0);
        int after = buf.length - gapEnd;
        if (amount > after) {
            amount = after;
        }
        for (int i = 0; i < amount; i++) {
            buf[gapStart] = buf[gapEnd];
            gapStart++;
            gapEnd++;
        }
        return amount;
    }

    @Override
    public int cursor() {
        return gapStart;
    }

    @Override
    public int length() {
        return gapStart + (buf.length - gapEnd);
    }

    @Override
    public String text() {
        byte[] out = new byte[length()];
        System.arraycopy(buf, 0, out, 0, gapStart);
        System.arraycopy(buf, gapEnd, out, gapStart, buf.length - gapEnd);
        return new String(out, java.nio.charset.StandardCharsets.US_ASCII);
    }

    public Types.GapSnapshot snapshot() {
        return new Types.GapSnapshot(text(), cursor(), length());
    }
}
