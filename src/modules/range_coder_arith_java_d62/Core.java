package com.igorkan.modules.range_coder_arith_java_d62;

import java.util.*;

public final class Core implements Contract {
    private static final long TOP = 0xFFFFFFFFL;
    private static final long HALF = 0x80000000L;
    private static final long QUARTER = 0x40000000L;
    private static final long THREE_QUARTERS = 0xC0000000L;
    private static final int CODE_BITS = 32;
    private static final int MAX_TOTAL = 1 << 15;

    private static final class BitWriter {
        private final java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        private int cur;
        private int used;

        void write(long bit) {
            cur = (cur << 1) | (int) (bit & 1L);
            used++;
            if (used == 8) {
                out.write(cur & 0xFF);
                cur = 0;
                used = 0;
            }
        }

        byte[] finish() {
            if (used > 0) {
                cur <<= 8 - used;
                out.write(cur & 0xFF);
            }
            return out.toByteArray();
        }
    }

    private static final class BitReader {
        private final byte[] data;
        private int pos;
        private int cur;
        private int left;

        BitReader(byte[] data) {
            this.data = data;
        }

        long read() {
            if (left == 0) {
                if (pos >= data.length) {
                    return 0L;
                }
                cur = data[pos] & 0xFF;
                pos++;
                left = 8;
            }
            int bit = (cur >> 7) & 1;
            cur = (cur << 1) & 0xFF;
            left--;
            return bit;
        }
    }

    private static final class Model {
        private final int[] freq = new int[Types.CODER_ALPHABET];
        private int total;

        Model() {
            java.util.Arrays.fill(freq, 1);
            total = Types.CODER_ALPHABET;
        }

        long cumulative(int sym) {
            long sum = 0L;
            for (int i = 0; i < sym; i++) {
                sum += freq[i];
            }
            return sum;
        }

        long frequency(int sym) {
            return freq[sym];
        }

        long total() {
            return total;
        }

        void update(int sym) {
            freq[sym]++;
            total++;
            if (total >= MAX_TOTAL) {
                total = 0;
                for (int i = 0; i < Types.CODER_ALPHABET; i++) {
                    int f = (freq[i] + 1) / 2;
                    if (f == 0) f = 1;
                    freq[i] = f;
                    total += f;
                }
            }
        }

        int lookup(long target) {
            long acc = 0L;
            for (int i = 0; i < Types.CODER_ALPHABET; i++) {
                long f = freq[i];
                if (target >= acc && target < acc + f) {
                    return i;
                }
                acc += f;
            }
            return Types.CODER_EOF;
        }
    }

    private static final class Encoder {
        private long low;
        private long high = TOP;
        private int pending;
        private final BitWriter out = new BitWriter();

        void emit(long bit) {
            out.write(bit);
            while (pending > 0) {
                out.write(bit ^ 1L);
                pending--;
            }
        }

        void encode(long cum, long freq, long total) {
            long range = high - low + 1;
            high = low + range * (cum + freq) / total - 1;
            low += range * cum / total;
            while (true) {
                if (high < HALF) {
                    emit(0L);
                } else if (low >= HALF) {
                    emit(1L);
                    low -= HALF;
                    high -= HALF;
                } else if (low >= QUARTER && high < THREE_QUARTERS) {
                    pending++;
                    low -= QUARTER;
                    high -= QUARTER;
                } else {
                    break;
                }
                low <<= 1;
                high = (high << 1) | 1L;
            }
        }

        byte[] finish() {
            pending++;
            if (low < QUARTER) {
                emit(0L);
            } else {
                emit(1L);
            }
            return out.finish();
        }
    }

    private static final class Decoder {
        private long low;
        private long high = TOP;
        private long code;
        private final BitReader input;

        Decoder(byte[] data) {
            input = new BitReader(data);
            for (int i = 0; i < CODE_BITS; i++) {
                code = (code << 1) | input.read();
            }
        }

        long target(long total) {
            long range = high - low + 1;
            return ((code - low + 1) * total - 1) / range;
        }

        void update(long cum, long freq, long total) {
            long range = high - low + 1;
            high = low + range * (cum + freq) / total - 1;
            low += range * cum / total;
            while (true) {
                if (high < HALF) {
                } else if (low >= HALF) {
                    code -= HALF;
                    low -= HALF;
                    high -= HALF;
                } else if (low >= QUARTER && high < THREE_QUARTERS) {
                    code -= QUARTER;
                    low -= QUARTER;
                    high -= QUARTER;
                } else {
                    break;
                }
                low <<= 1;
                high = (high << 1) | 1L;
                code = (code << 1) | input.read();
            }
        }
    }

    @Override
    public byte[] encode(byte[] data) {
        Encoder encoder = new Encoder();
        Model model = new Model();
        for (byte b : data) {
            int sym = b & 0xFF;
            encoder.encode(model.cumulative(sym), model.frequency(sym), model.total());
            model.update(sym);
        }
        encoder.encode(model.cumulative(Types.CODER_EOF), model.frequency(Types.CODER_EOF), model.total());
        return encoder.finish();
    }

    @Override
    public byte[] decode(byte[] data) {
        Decoder decoder = new Decoder(data);
        Model model = new Model();
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        for (int steps = 0; steps < (1 << 22); steps++) {
            long target = decoder.target(model.total());
            int sym = model.lookup(target);
            decoder.update(model.cumulative(sym), model.frequency(sym), model.total());
            model.update(sym);
            if (sym == Types.CODER_EOF) {
                break;
            }
            out.write(sym);
        }
        return out.toByteArray();
    }

    public Types.CoderStats stats(byte[] input, byte[] output) {
        return new Types.CoderStats(input.length, output.length);
    }
}
