package com.igorkan.modules.game_of_life_step_java_d68;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    boolean[] blinker = new boolean[9];
    blinker[3] = true;
    blinker[4] = true;
    blinker[5] = true;
    Types.LifeBoard vertical = core.step(new Types.LifeBoard(3, 3, blinker));
    if (vertical.rows() != 3 || vertical.cols() != 3 || !vertical.cells()[1]
            || !vertical.cells()[4] || !vertical.cells()[7] || vertical.cells()[3]) {
        throw new AssertionError("blinker step one");
    }
    Types.LifeBoard horizontal = core.step(vertical);
    if (!horizontal.cells()[3] || !horizontal.cells()[4] || !horizontal.cells()[5]
            || horizontal.cells()[1] || horizontal.cells()[7]) {
        throw new AssertionError("blinker step two");
    }
    boolean[] block = new boolean[16];
    block[5] = true;
    block[6] = true;
    block[9] = true;
    block[10] = true;
    Types.LifeBoard stable = core.step(new Types.LifeBoard(4, 4, block));
    for (int i = 0; i < block.length; i++) {
        if (stable.cells()[i] != block[i]) {
            throw new AssertionError("block stability at " + i);
        }
    }
    boolean[] lone = new boolean[16];
    lone[5] = true;
    Types.LifeBoard dead = core.step(new Types.LifeBoard(4, 4, lone));
    for (boolean value : dead.cells()) {
        if (value) {
            throw new AssertionError("lone cell survived");
        }
    }
    Types.LifeBoard empty = core.step(new Types.LifeBoard(3, 3, new boolean[9]));
    if (empty.cells().length != 9) {
        throw new AssertionError("empty board size");
    }
        Invariants.ensure(true, "unit ok");
    }
}
