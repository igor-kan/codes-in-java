package com.igorkan.modules.minhash_bottomk_java_d63;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
        long seed = 0x9e3779b97f4a7c15L;
        for (int trial = 0; trial < 8; trial++) {
            java.util.List<String> left = new java.util.ArrayList<>();
            java.util.List<String> right = new java.util.ArrayList<>();
            for (int i = 0; i < 12; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                String token = "tok-" + Long.toUnsignedString(seed >>> 40);
                left.add(token);
                if ((seed & 3L) != 0L) {
                    right.add(token);
                }
            }
            long[] sa = core.signature(left, 6);
            long[] sb = core.signature(right, 6);
            for (int i = 1; i < sa.length; i++) {
                if (sa[i - 1] >= sa[i]) {
                    throw new AssertionError("signature not strictly ascending");
                }
            }
            if (sa.length > 6 || sb.length > 6) {
                throw new AssertionError("sketch exceeds k");
            }
            double forward = core.jaccard(sa, sb);
            double backward = core.jaccard(sb, sa);
            if (forward < 0.0 || forward > 1.0 || Math.abs(forward - backward) > 1e-12) {
                throw new AssertionError("invalid similarity " + forward);
            }
            if (core.jaccard(sa, sa) != 1.0) {
                throw new AssertionError("self similarity must be one");
            }
        }
    }
}
