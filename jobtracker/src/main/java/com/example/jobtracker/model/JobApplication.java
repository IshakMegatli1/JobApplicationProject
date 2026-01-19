package com.example.jobtracker.model;

import java.time.LocalDate;

public class JobApplication {

    private Long id;
    private String companyName;
    private String position;
    private ApplicationStatus status;
    private LocalDate dateApplied;

    // Constructor
    public JobApplication(Long id, String companyName, String position, LocalDate dateApplied) {
        this.id = id;
        this.companyName = companyName;
        this.position = position;
        this.dateApplied = dateApplied;
        this.status = ApplicationStatus.APPLIED;
    }

    // Getters & Setters (Encapsulation)
    public Long getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getPosition() {
        return position;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public LocalDate getDateApplied() {
        return dateApplied;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return companyName + " | " + position + " | " + status + " | " + dateApplied;
    }
}
