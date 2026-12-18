package com.igorkan.modules.job_sequencing_deadline_d71;

public final class Types {
    private Types() {}
    public record JobSpec(int deadline, long profit) {}

    public record ScheduleResult(long totalProfit, int count, int[] slots) {}
}
