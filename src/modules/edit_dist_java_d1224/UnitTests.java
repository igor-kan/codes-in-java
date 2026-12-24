package com.igorkan.modules.edit_dist_java_d1224;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        if (c.editDistance("kitten", "sitting") != 3) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
