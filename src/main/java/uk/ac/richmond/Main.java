package uk.ac.richmond;
import uk.ac.richmond.service.Service;
import uk.ac.richmond.service.Service_Imp;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Service service = new Service_Imp();

        //Service 1
        service.getAllApplicationsForAField("Business Management")
                .forEach(application ->  System.out.println("Applicant name: "+
                        application.getApplicant().getName() + " ,No "+ application.getNo() +
                        ", Date: "+application.getDate()));

        //Service 2

        System.out.println("*****************Service 2**********");
        LocalDate target_date = LocalDate.of(2026, 1, 1);
        service.getAllApplicationsSubmittedAfterADate(target_date)
                .forEach(application -> System.out.println("Applicant name: "+
                        application.getApplicant().getName() + " ,No "+ application.getNo() +
                        ", Date: "+application.getDate()));


        //Service 3

        System.out.println("*****************Service 3**********");
        service.getAllJobsThatAreClosedOrOpen(false)
                .forEach(job -> System.out.println("Job Field: "+
                        job.getField() + " , closing date "+ job.getClosing_date() +
                        ", Job ID: "+job.getId()));


        //Service 4

        System.out.println("*****************Service 4**********");
        service.getAllApplicationByStatus(1)
                .forEach(application -> System.out.println("Applicant name: "+
                        application.getApplicant().getName() + " ,No "+ application.getNo() +
                        ", Date: "+application.getDate()));


    }




}
