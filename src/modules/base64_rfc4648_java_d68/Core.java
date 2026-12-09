package com.igorkan.modules.base64_rfc4648_java_d68;

import java.util.*;

public final class Core implements Contract {
    private static final char[] ALPHABET =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();

    private static int symbolValue(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            return ch - 'A';
        }
        if (ch >= 'a' && ch <= 'z') {
            return ch - 'a' + 26;
        }
        if (ch >= '0' && ch <= '9') {
            return ch - '0' + 52;
        }
        if (ch == '+') {
            return 62;
        }
        if (ch == '/') {
            return 63;
        }
        return -1;
    }

    @Override
    public Types.EncodedText encode(byte[] data) {
        if (data == null) {
            return new Types.EncodedText("", 0);
        }
        StringBuilder sb = new StringBuilder((data.length + 2) / 3 * 4);
        int i = 0;
        while (i + 2 < data.length) {
            int triple = ((data[i] & 0xFF) << 16) | ((data[i + 1] & 0xFF) << 8) | (data[i + 2] & 0xFF);
            sb.append(ALPHABET[(triple >>> 18) & 63]);
            sb.append(ALPHABET[(triple >>> 12) & 63]);
            sb.append(ALPHABET[(triple >>> 6) & 63]);
            sb.append(ALPHABET[triple & 63]);
            i += 3;
        }
        int remaining = data.length - i;
        if (remaining == 1) {
            int triple = (data[i] & 0xFF) << 16;
            sb.append(ALPHABET[(triple >>> 18) & 63]);
            sb.append(ALPHABET[(triple >>> 12) & 63]);
            sb.append("==");
        } else if (remaining == 2) {
            int triple = ((data[i] & 0xFF) << 16) | ((data[i + 1] & 0xFF) << 8);
            sb.append(ALPHABET[(triple >>> 18) & 63]);
            sb.append(ALPHABET[(triple >>> 12) & 63]);
            sb.append(ALPHABET[(triple >>> 6) & 63]);
            sb.append('=');
        }
        int pad = (3 - remaining % 3) % 3;
        return new Types.EncodedText(sb.toString(), pad);
    }

    @Override
    public byte[] decode(String text) {
        if (text == null || text.isEmpty()) {
            return new byte[0];
        }
        ArrayList<Byte> out = new ArrayList<>();
        int buffer = 0;
        int bits = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == '=') {
                break;
            }
            int value = symbolValue(ch);
            if (value < 0) {
                continue;
            }
            buffer = (buffer << 6) | value;
            bits += 6;
            if (bits >= 8) {
                bits -= 8;
                out.add((byte) ((buffer >>> bits) & 0xFF));
            }
        }
        byte[] result = new byte[out.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = out.get(i);
        }
        return result;
    }
}
