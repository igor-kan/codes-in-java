package com.igorkan.modules.job_sequencing_deadline_d71;

public interface Contract {
    Types.ScheduleResult scheduleJobs(Types.JobSpec[] jobs);
}
