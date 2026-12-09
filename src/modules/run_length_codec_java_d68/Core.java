package com.igorkan.modules.run_length_codec_java_d68;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.Run[] encode(String text) {
        if (text == null || text.isEmpty()) {
            return new Types.Run[0];
        }
        ArrayList<Types.Run> runs = new ArrayList<>();
        int start = 0;
        for (int i = 1; i <= text.length(); i++) {
            if (i == text.length() || text.charAt(i) != text.charAt(start)) {
                runs.add(new Types.Run(text.charAt(start), i - start));
                start = i;
            }
        }
        return runs.toArray(new Types.Run[0]);
    }

    @Override
    public String decode(Types.Run[] runs) {
        if (runs == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Types.Run run : runs) {
            int count = Math.max(0, run.length());
            for (int i = 0; i < count; i++) {
                sb.append(run.symbol());
            }
        }
        return sb.toString();
    }
}
