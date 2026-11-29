package com.igorkan.modules.gap_buffer_text_java_d62;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core g = new Core();
        List<Byte> reference = new ArrayList<>();
        int cursor = 0;
        long seed = 0x0123456789abcdefL;
        for (int step = 0; step < 500; step++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int choice = (int) ((seed >>> 1) % 100);
            if (choice < 40) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int n = (int) ((seed >>> 1) % 5) + 1;
                byte[] ins = new byte[n];
                for (int i = 0; i < n; i++) {
                    seed = seed * 6364136223846793005L + 1442695040888963407L;
                    ins[i] = (byte) ('a' + (seed >>> 1) % 6);
                }
                g.insert(new String(ins, java.nio.charset.StandardCharsets.US_ASCII));
                for (int i = 0; i < n; i++) reference.add(cursor + i, ins[i]);
                cursor += n;
            } else if (choice < 65) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int n = Math.min((int) ((seed >>> 1) % 7), cursor);
                g.deleteBack(n);
                reference.subList(cursor - n, cursor).clear();
                cursor -= n;
            } else if (choice < 85) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int n = Math.min((int) ((seed >>> 1) % 7), cursor);
                g.moveLeft(n);
                cursor -= n;
            } else {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int n = Math.min((int) ((seed >>> 1) % 7), reference.size() - cursor);
                g.moveRight(n);
                cursor += n;
            }
            byte[] want = new byte[reference.size()];
            for (int i = 0; i < want.length; i++) want[i] = reference.get(i);
            String wantText = new String(want, java.nio.charset.StandardCharsets.US_ASCII);
            if (g.cursor() != cursor) throw new AssertionError("step " + step + " cursor");
            if (!g.text().equals(wantText)) throw new AssertionError("step " + step + " text");
            if (g.length() != reference.size()) throw new AssertionError("step " + step + " length");
        }
        if (reference.isEmpty()) throw new AssertionError("no text generated");
        if (g.snapshot().cursor() != cursor) throw new AssertionError("snapshot cursor");
    }
}
