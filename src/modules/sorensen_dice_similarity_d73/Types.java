package com.igorkan.modules.sorensen_dice_similarity_d73;

public final class Types {
    private Types() {}
    public record DiceResult(double coefficient, int intersection, int totalBigrams) {}
}
