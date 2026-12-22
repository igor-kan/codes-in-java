package com.igorkan.modules.lehmer_perm_rank_d72;

public interface Contract {
    Types.PermCode unrank(int n, long rank);

    long rankOf(int[] permutation);
}
