package com.example.jobtracker.dto;

import com.example.jobtracker.model.ApplicationStatus;

import java.time.LocalDate;

public class JobApplicationResponseDTO {
    
    private Long id;
    private String companyName;
    private String position;
    private ApplicationStatus status;
    private LocalDate dateApplied;
    private String notes;

    public JobApplicationResponseDTO() {
    }

    public JobApplicationResponseDTO(Long id, String companyName, String position, 
                                    ApplicationStatus status, LocalDate dateApplied, String notes) {
        this.id = id;
        this.companyName = companyName;
        this.position = position;
        this.status = status;
        this.dateApplied = dateApplied;
        this.notes = notes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public LocalDate getDateApplied() {
        return dateApplied;
    }

    public void setDateApplied(LocalDate dateApplied) {
        this.dateApplied = dateApplied;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
