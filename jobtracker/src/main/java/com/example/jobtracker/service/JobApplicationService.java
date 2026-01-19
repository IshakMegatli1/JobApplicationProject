package com.example.jobtracker.service;

import com.example.jobtracker.model.ApplicationStatus;
import com.example.jobtracker.model.JobApplication;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class JobApplicationService {

    private final List<JobApplication> applications = new ArrayList<>();
    private Long nextId = 1L;

    public JobApplication addApplication(String company, String position, LocalDate dateApplied) {
        JobApplication app = new JobApplication(nextId++, company, position, dateApplied);
        applications.add(app);
        return app;
    }

    public List<JobApplication> getAllApplications() {
        return applications;
    }

    public boolean updateStatus(Long id, ApplicationStatus newStatus) {
        for (JobApplication app : applications) {
            if (app.getId().equals(id)) {
                app.setStatus(newStatus);
                return true;
            }
        }
        return false;
    }

    public boolean deleteApplication(Long id) {
        return applications.removeIf(app -> app.getId().equals(id));
    }
}
