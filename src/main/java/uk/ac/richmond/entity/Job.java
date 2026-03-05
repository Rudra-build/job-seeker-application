package uk.ac.richmond.entity;

import java.time.LocalDate;

public class Job {
    private int id;
    private String title;
    private String field;
    private LocalDate closing_date;
    private int salary;

    public Job() {
    }

    public Job(int id, String title, String field, LocalDate closing_date, int salary) {
        this.id = id;
        this.title = title;
        this.field = field;
        this.closing_date = closing_date;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public LocalDate getClosing_date() {
        return closing_date;
    }

    public void setClosing_date(LocalDate closing_date) {
        this.closing_date = closing_date;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
