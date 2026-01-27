package com.example.jobtracker.service;

import com.example.jobtracker.model.ApplicationStatus;
import com.example.jobtracker.model.JobApplication;
import com.example.jobtracker.repository.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository repository;

    public JobApplication addApplication(String company, String position, LocalDate dateApplied, String notes) {
        JobApplication app = new JobApplication(null, company, position, dateApplied, notes);
        return repository.save(app);
    }

    public List<JobApplication> getAllApplications() {
        return repository.findAll();
    }

    public Optional<JobApplication> getApplicationById(Long id) {
        return repository.findById(id);
    }

    public boolean updateStatus(Long id, ApplicationStatus newStatus) {
        Optional<JobApplication> optionalApp = repository.findById(id);
        if (optionalApp.isPresent()) {
            JobApplication app = optionalApp.get();
            app.setStatus(newStatus);
            repository.save(app);
            return true;
        }
        return false;
    }

    public boolean deleteApplication(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
