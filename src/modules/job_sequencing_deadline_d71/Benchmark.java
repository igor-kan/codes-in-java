package com.igorkan.modules.job_sequencing_deadline_d71;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    Types.JobSpec[] jobs = {
        new Types.JobSpec(2, 100L),
        new Types.JobSpec(1, 19L),
        new Types.JobSpec(2, 27L),
        new Types.JobSpec(1, 25L),
        new Types.JobSpec(3, 15L),
        new Types.JobSpec(4, 60L),
        new Types.JobSpec(3, 40L),
    };
    for (int rep = 0; rep < 3000; rep++) {
        sink += core.scheduleJobs(jobs).totalProfit();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("job_sequencing_deadline_d71 ns=" + ns + " sink=" + sink);
    }
}
