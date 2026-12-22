package com.igorkan.modules.lehmer_perm_rank_d72;

public final class Types {
    private Types() {}
    public record PermCode(int[] permutation, long rank) {}
}
