package com.example.jobtracker.controller;

import com.example.jobtracker.model.ApplicationStatus;
import com.example.jobtracker.model.JobApplication;
import com.example.jobtracker.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    // GET all applications
    @GetMapping
    public List<JobApplication> getAllApplications() {
        return jobApplicationService.getAllApplications();
    }

    // GET application by ID
    @GetMapping("/{id}")
    public ResponseEntity<JobApplication> getApplicationById(@PathVariable Long id) {
        return jobApplicationService.getApplicationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - Create new application
    @PostMapping
    public ResponseEntity<JobApplication> createApplication(@RequestBody JobApplicationRequest request) {
        JobApplication application = jobApplicationService.addApplication(
                request.getCompanyName(),
                request.getPosition(),
                request.getDateApplied(),
                request.getNotes()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(application);
    }

    // PUT - Update application status
    @PutMapping("/{id}/status")
    public ResponseEntity<String> updateStatus(@PathVariable Long id, @RequestBody StatusUpdateRequest request) {
        boolean updated = jobApplicationService.updateStatus(id, request.getStatus());
        if (updated) {
            return ResponseEntity.ok("Status updated successfully");
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE application
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteApplication(@PathVariable Long id) {
        boolean deleted = jobApplicationService.deleteApplication(id);
        if (deleted) {
            return ResponseEntity.ok("Application deleted successfully");
        }
        return ResponseEntity.notFound().build();
    }

    // Inner classes for request bodies
    static class JobApplicationRequest {
        private String companyName;
        private String position;
        private java.time.LocalDate dateApplied;
        private String notes;

        public String getCompanyName() {
            return companyName;
        }

        public void setCompanyName(String companyName) {
            this.companyName = companyName;
        }

        public String getPosition() {
            return position;
        }

        public void setPosition(String position) {
            this.position = position;
        }

        public java.time.LocalDate getDateApplied() {
            return dateApplied;
        }

        public void setDateApplied(java.time.LocalDate dateApplied) {
            this.dateApplied = dateApplied;
        }

        public String getNotes() {
            return notes;
        }

        public void setNotes(String notes) {
            this.notes = notes;
        }
    }

    static class StatusUpdateRequest {
        private ApplicationStatus status;

        public ApplicationStatus getStatus() {
            return status;
        }

        public void setStatus(ApplicationStatus status) {
            this.status = status;
        }
    }
}
