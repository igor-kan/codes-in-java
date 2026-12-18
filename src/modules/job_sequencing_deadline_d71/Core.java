package com.igorkan.modules.job_sequencing_deadline_d71;

import java.util.*;

public final class Core implements Contract {
    private static int findSlot(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    @Override
    public Types.ScheduleResult scheduleJobs(Types.JobSpec[] jobs) {
        int n = jobs.length;
        if (n == 0) {
            return new Types.ScheduleResult(0L, 0, new int[0]);
        }
        int maxDeadline = 0;
        for (Types.JobSpec job : jobs) {
            if (job.deadline() > maxDeadline) {
                maxDeadline = job.deadline();
            }
        }
        int limitSlots = Math.min(maxDeadline, n);
        if (limitSlots <= 0) {
            return new Types.ScheduleResult(0L, 0, new int[0]);
        }
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> {
            int cmp = Long.compare(jobs[b].profit(), jobs[a].profit());
            if (cmp != 0) {
                return cmp;
            }
            cmp = Integer.compare(jobs[a].deadline(), jobs[b].deadline());
            if (cmp != 0) {
                return cmp;
            }
            return Integer.compare(a, b);
        });
        int[] parent = new int[limitSlots + 1];
        for (int i = 0; i <= limitSlots; i++) {
            parent[i] = i;
        }
        int[] slots = new int[limitSlots];
        Arrays.fill(slots, -1);
        long totalProfit = 0L;
        int count = 0;
        for (int i = 0; i < n; i++) {
            int idx = order[i];
            int rawDeadline = jobs[idx].deadline();
            if (rawDeadline <= 0) {
                continue;
            }
            int deadline = Math.min(rawDeadline, limitSlots);
            int slot = findSlot(parent, deadline);
            if (slot == 0) {
                continue;
            }
            slots[slot - 1] = idx;
            parent[slot] = findSlot(parent, slot - 1);
            totalProfit += jobs[idx].profit();
            count++;
        }
        return new Types.ScheduleResult(totalProfit, count, slots);
    }
}
