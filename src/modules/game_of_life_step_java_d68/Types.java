package com.igorkan.modules.game_of_life_step_java_d68;

public final class Types {
    private Types() {}
    public record LifeBoard(int rows, int cols, boolean[] cells) {}
}
