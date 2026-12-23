package com.igorkan.modules.langton_ant_turmite_d73;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
Types.AntResult first = core.simulate(1, 0, 0, 0);
if (first.blackCount() != 1 || first.steps() != 1
    || first.row() != 0 || first.col() != 1 || first.direction() != 1
    || first.blackCells().length != 1
    || first.blackCells()[0] != Core.encodeCell(0, 0)) {
    throw new AssertionError("first step " + Arrays.toString(first.blackCells())
        + " pos=" + first.row() + "," + first.col() + " dir=" + first.direction());
}
Types.AntResult four = core.simulate(4, 0, 0, 0);
if (four.blackCount() != 4 || four.steps() != 4
    || four.row() != 0 || four.col() != 0 || four.direction() != 0) {
    throw new AssertionError("four steps pos=" + four.row() + "," + four.col()
        + " dir=" + four.direction() + " count=" + four.blackCount());
}
long[] expectedFour = {
    Core.encodeCell(0, 0), Core.encodeCell(0, 1),
    Core.encodeCell(1, 0), Core.encodeCell(1, 1)
};
for (long cell : expectedFour) {
    if (Arrays.binarySearch(four.blackCells(), cell) < 0) {
        throw new AssertionError("missing expected cell " + cell);
    }
}
Types.AntResult five = core.simulate(5, 0, 0, 0);
if (five.blackCount() != 3 || five.row() != 0 || five.col() != -1 || five.direction() != 3) {
    throw new AssertionError("five steps pos=" + five.row() + "," + five.col()
        + " dir=" + five.direction() + " count=" + five.blackCount());
}
if (Arrays.binarySearch(five.blackCells(), Core.encodeCell(0, 0)) >= 0) {
    throw new AssertionError("starting cell should be erased after fifth step");
}
Types.AntResult idle = core.simulate(0, 5, -3, 6);
if (idle.blackCount() != 0 || idle.steps() != 0 || idle.row() != 5 || idle.col() != -3
    || idle.direction() != 2 || idle.blackCells().length != 0) {
    throw new AssertionError("idle simulation result");
}
Types.AntResult negative = core.simulate(-7, 1, 2, -1);
if (negative.steps() != 0 || negative.blackCount() != 0
    || negative.row() != 1 || negative.col() != 2 || negative.direction() != 3) {
    throw new AssertionError("negative steps result");
}
Types.AntResult custom = core.simulate(1, 10, -10, 2);
if (custom.blackCount() != 1 || custom.direction() != 3
    || custom.row() != 10 || custom.col() != -11
    || custom.blackCells()[0] != Core.encodeCell(10, -10)) {
    throw new AssertionError("custom start result");
}
Types.AntResult hundred = core.simulate(100, 0, 0, 0);
if ((hundred.blackCount() & 1) != 0 || hundred.blackCount() > 100) {
    throw new AssertionError("hundred steps parity or bound");
}
for (int i = 1; i < hundred.blackCells().length; i++) {
    if (hundred.blackCells()[i - 1] >= hundred.blackCells()[i]) {
        throw new AssertionError("black cells not strictly sorted");
    }
}
Types.AntResult repeated = core.simulate(4, 0, 0, 0);
if (!Arrays.equals(repeated.blackCells(), four.blackCells())
    || repeated.row() != four.row() || repeated.direction() != four.direction()) {
    throw new AssertionError("nondeterministic simulation");
}
        Invariants.ensure(true, "unit ok");
    }
}
