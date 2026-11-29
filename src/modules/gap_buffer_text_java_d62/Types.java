package com.igorkan.modules.gap_buffer_text_java_d62;

public final class Types {
    private Types() {}
    public record GapSnapshot(String text, int cursor, int length) {}
}
