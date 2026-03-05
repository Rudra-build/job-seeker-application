package uk.ac.richmond.service;

import uk.ac.richmond.entity.Application;
import uk.ac.richmond.entity.Job;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface Service {
    public List<Application> getAllApplicationsForAField(String field);
    public List<Application> getAllApplicationsSubmittedAfterADate(LocalDate this_date);
    public List<Job> getAllJobsThatAreClosedOrOpen(boolean is_closed);
    public List<Application> getAllApplicationByStatus(int status);
    public Optional<Application> getApplicationById(int applicant_id);
}
