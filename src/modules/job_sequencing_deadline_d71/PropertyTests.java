package com.igorkan.modules.job_sequencing_deadline_d71;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 710200L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 9L);
        Types.JobSpec[] jobs = new Types.JobSpec[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int deadline = (int) ((seed >>> 1) % 7L);
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            long profit = 1L + ((seed >>> 1) % 50L);
            jobs[i] = new Types.JobSpec(deadline, profit);
        }
        long want = 0L;
        for (int mask = 0; mask < (1 << n); mask++) {
            boolean feasible = true;
            long total = 0L;
            int maxDeadline = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                if (jobs[i].deadline() <= 0) {
                    feasible = false;
                    break;
                }
                total += jobs[i].profit();
                if (jobs[i].deadline() > maxDeadline) {
                    maxDeadline = jobs[i].deadline();
                }
            }
            if (feasible) {
                for (int limit = 1; limit <= maxDeadline; limit++) {
                    int count = 0;
                    for (int i = 0; i < n; i++) {
                        if ((mask & (1 << i)) != 0 && jobs[i].deadline() <= limit) {
                            count++;
                        }
                    }
                    if (count > limit) {
                        feasible = false;
                        break;
                    }
                }
            }
            if (feasible && total > want) {
                want = total;
            }
        }
        Types.ScheduleResult got = core.scheduleJobs(jobs);
        if (got.totalProfit() != want) {
            throw new AssertionError("trial " + trial + " profit " + got.totalProfit() + " want " + want);
        }
        if (got.totalProfit() < 0L) {
            throw new AssertionError("trial " + trial + " negative profit");
        }
        boolean[] used = new boolean[n];
        long sum = 0L;
        int seenCount = 0;
        for (int s = 0; s < got.slots().length; s++) {
            int idx = got.slots()[s];
            if (idx == -1) {
                continue;
            }
            if (idx < 0 || idx >= n) {
                throw new AssertionError("trial " + trial + " bad job index");
            }
            if (jobs[idx].deadline() < s + 1) {
                throw new AssertionError("trial " + trial + " deadline violation");
            }
            if (used[idx]) {
                throw new AssertionError("trial " + trial + " duplicate job");
            }
            used[idx] = true;
            sum += jobs[idx].profit();
            seenCount++;
        }
        if (seenCount != got.count() || sum != got.totalProfit()) {
            throw new AssertionError("trial " + trial + " accounting mismatch");
        }
    }
    }
}
