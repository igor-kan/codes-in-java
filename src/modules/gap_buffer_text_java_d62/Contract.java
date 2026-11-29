package com.igorkan.modules.gap_buffer_text_java_d62;

public interface Contract {
    void insert(String text);
    int deleteBack(int n);
    int moveLeft(int n);
    int moveRight(int n);
    int cursor();
    int length();
    String text();
}
