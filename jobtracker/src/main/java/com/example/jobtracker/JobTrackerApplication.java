package com.example.jobtracker;

import com.example.jobtracker.model.ApplicationStatus;
import com.example.jobtracker.service.JobApplicationService;

import java.time.LocalDate;

public class JobTrackerApplication {

    public static void main(String[] args) {

        JobApplicationService service = new JobApplicationService();

        service.addApplication("Google", "Backend Intern", LocalDate.now());
        service.addApplication("Amazon", "Cloud Intern", LocalDate.now());

        service.updateStatus(1L, ApplicationStatus.INTERVIEW);

        service.getAllApplications().forEach(System.out::println);
    }
}

