package uk.ac.richmond.entity;

import java.time.LocalDate;

public class Application {
    private int no;
    private LocalDate date;
    private int status;
    private Applicant applicant;
    private Job job;

    public Application() {
    }

    public Application(int no, LocalDate date, int status, Applicant applicant, Job job) {
        this.no = no;
        this.date = date;
        this.status = status;
        this.applicant = applicant;
        this.job = job;
    }

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Applicant getApplicant() {
        return applicant;
    }

    public void setApplicant(Applicant applicant) {
        this.applicant = applicant;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }
}
