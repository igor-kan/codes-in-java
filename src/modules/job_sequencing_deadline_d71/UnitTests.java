package com.igorkan.modules.job_sequencing_deadline_d71;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.ScheduleResult got = core.scheduleJobs(new Types.JobSpec[]{
        new Types.JobSpec(2, 100L),
        new Types.JobSpec(1, 19L),
        new Types.JobSpec(2, 27L),
        new Types.JobSpec(1, 25L),
        new Types.JobSpec(3, 15L),
    });
    if (got.totalProfit() != 142L || got.count() != 3) {
        throw new AssertionError("classic schedule " + got);
    }
    if (!Arrays.equals(got.slots(), new int[]{2, 0, 4})) {
        throw new AssertionError("classic slots " + Arrays.toString(got.slots()));
    }
    Types.ScheduleResult same = core.scheduleJobs(new Types.JobSpec[]{
        new Types.JobSpec(1, 5L),
        new Types.JobSpec(1, 9L),
        new Types.JobSpec(1, 7L),
    });
    if (same.totalProfit() != 9L || same.count() != 1) {
        throw new AssertionError("same deadline " + same);
    }
    Types.ScheduleResult empty = core.scheduleJobs(new Types.JobSpec[0]);
    if (empty.totalProfit() != 0L || empty.count() != 0 || empty.slots().length != 0) {
        throw new AssertionError("empty schedule " + empty);
    }
    Types.ScheduleResult ignored = core.scheduleJobs(new Types.JobSpec[]{
        new Types.JobSpec(0, 10L),
        new Types.JobSpec(-2, 100L),
    });
    if (ignored.totalProfit() != 0L || ignored.count() != 0) {
        throw new AssertionError("ignored deadlines " + ignored);
    }
    Types.ScheduleResult clamped = core.scheduleJobs(new Types.JobSpec[]{
        new Types.JobSpec(100, 3L),
        new Types.JobSpec(50, 4L),
    });
    if (clamped.totalProfit() != 7L || clamped.count() != 2 || clamped.slots().length != 2) {
        throw new AssertionError("clamped schedule " + clamped);
    }
        Invariants.ensure(true, "unit ok");
    }
}
