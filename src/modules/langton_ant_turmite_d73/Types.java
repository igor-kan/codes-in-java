package com.igorkan.modules.langton_ant_turmite_d73;

public final class Types {
    private Types() {}
    public record AntResult(
    long[] blackCells,
    int blackCount,
    int steps,
    int row,
    int col,
    int direction
) {}
}
