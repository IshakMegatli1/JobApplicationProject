package com.example.jobtracker.model;

import java.time.LocalDate;

public class JobApplication {

    private Long id;
    private String companyName;
    private String position;
    private ApplicationStatus status;
    private LocalDate dateApplied;
    private String notes;

    // Default constructor for JSON deserialization
    public JobApplication() {
    }

    // Constructor
    public JobApplication(Long id, String companyName, String position, LocalDate dateApplied, String notes) {
        this.id = id;
        this.companyName = companyName;
        this.position = position;
        this.dateApplied = dateApplied;
        this.notes = notes;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return companyName + " | " + position + " | " + status + " | " + dateApplied + 
               (notes != null && !notes.isEmpty() ? " | Notes: " + notes : "");
    }
}
