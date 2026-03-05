package uk.ac.richmond.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.richmond.entity.Application;
import uk.ac.richmond.entity.Job;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class Service_ImpTest {
    private Service service;

    @BeforeEach
    public void setUp()
    {
      service = new Service_Imp();
    }
    @Test
    public void TestGetAllApplicationsForAField()
    {
        List<Application> applications_forAField = service.getAllApplicationsForAField("Software Engineering");
        List<Application> applications_forBVusiness = service.getAllApplicationsForAField("Business Management");
        assertEquals(2, applications_forAField.size());
        assertEquals(2, applications_forBVusiness.size());
    }
    @Test
    public void testGetAllApplicationsSubmittedAfterADate()
    {
        List<Application> apps_after_jan_2026 = service.getAllApplicationsSubmittedAfterADate(LocalDate.of(2026, 1, 1));
        assertEquals(3, apps_after_jan_2026.size());
    }
    @Test
    public void testGetAllJobsThatAreClosedOrOpen()
    {
        List<Job> jobs_that_are_closed = service.getAllJobsThatAreClosedOrOpen(false);
        assertEquals(1, jobs_that_are_closed.size());
    }
}
