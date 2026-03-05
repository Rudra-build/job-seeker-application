package uk.ac.richmond.service;

import uk.ac.richmond.entity.Applicant;
import uk.ac.richmond.entity.Application;
import uk.ac.richmond.entity.Job;

import java.time.LocalDate;
import java.util.*;

public class Service_Imp implements Service{
    private List<Application> applications;
    public Service_Imp() {
        //status can be 0, 1 or 2 (0 application made, 1 application accepted, 2 application rejected)
        //application 1
        applications = new ArrayList<>();
        applications.add(
                new Application(1, LocalDate.of(2025, 12, 31),
                        0,
                        new Applicant(1, "Ed Doe", "e.doe@gmail.com"),
                        new Job(1, "Software Engineering Developer", "Software Engineering",
                                LocalDate.of(2026, 2, 26), 35000)));
        //Application 2
        applications.add(
                new Application(2, LocalDate.of(2026, 1, 1),
                        1,
                        new Applicant(3, "Nick Longworth", "n.l@gmail.com"),
                        new Job(1, "Finance Director", "Business Management",
                                LocalDate.of(2026, 3, 26), 45000)));
        //Application 3
        applications.add(
                new Application(3, LocalDate.of(2026, 2, 26),
                        1,
                        new Applicant(4, "Phil Johns", "phil@gmail.com"),
                        new Job(1, "Retail Management", "Business Management",
                                LocalDate.of(2026, 2, 26), 65000)));
        //Application 4
        applications.add(
                new Application(4, LocalDate.of(2026, 2, 19),
                        2,
                        new Applicant(4, "Edward Stuarts", "ed@gmail.com"),
                        new Job(1, "Web Developer", "Software Engineering",
                                LocalDate.of(2026, 2, 20), 54500)));
    }
    @Override
    public List<Application> getAllApplicationsForAField(String field) {
        return applications.stream()
                .filter(application -> application.getJob().getField().equals(field))
                .toList();
    }

    @Override
    public List<Application> getAllApplicationsSubmittedAfterADate(LocalDate this_date) {
        return applications.stream()
                .filter(application ->
                        application.getDate().isAfter(this_date) || application.getDate().isEqual(this_date))
                .toList();
    }

    //is_closed is a boolean that is either true in which case we are looking for the closed jobs.
    //Otherwise we are looking for the jobs that are open

    @Override
    public List<Job> getAllJobsThatAreClosedOrOpen(boolean is_closed) {return applications.stream()
             .filter(application -> application.getDate().isBefore(LocalDate.now()) == is_closed)
             .map(Application::getJob)//(application -> application.getJob())
             .toList();
    }

    @Override
    public List<Application> getAllApplicationByStatus(int status) {
        return applications.stream()
                .filter(application -> application.getStatus() == status)
                .sorted(Comparator.comparing((Application a) -> a.getJob().getSalary()).reversed())
                .toList();
    }

    @Override
    public Optional<Application> getApplicationById(int applicant_id) {
        return applications.stream()
                .filter(application ->  application.getNo() == applicant_id)
                .findFirst();
    }


}




