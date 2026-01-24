package com.example.jobtracker.dto;

import com.example.jobtracker.model.ApplicationStatus;

public class JobApplicationUpdateDTO {
    
    private ApplicationStatus status;
    private String notes;

    public JobApplicationUpdateDTO() {
    }

    public JobApplicationUpdateDTO(ApplicationStatus status, String notes) {
        this.status = status;
        this.notes = notes;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
