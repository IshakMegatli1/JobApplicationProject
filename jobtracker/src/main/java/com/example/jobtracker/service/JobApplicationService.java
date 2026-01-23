package com.example.jobtracker.service;

import com.example.jobtracker.model.ApplicationStatus;
import com.example.jobtracker.model.JobApplication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobApplicationService {

    private final List<JobApplication> applications = new ArrayList<>();
    private Long nextId = 1L;

    public JobApplication addApplication(String company, String position, LocalDate dateApplied, String notes) {
        JobApplication app = new JobApplication(nextId++, company, position, dateApplied, notes);
        applications.add(app);
        return app;
    }

    public List<JobApplication> getAllApplications() {
        return applications;
    }

    public Optional<JobApplication> getApplicationById(Long id) {
        return applications.stream()
                .filter(app -> app.getId().equals(id))
                .findFirst();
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
