package com.example.jobtracker.dto;

import java.time.LocalDate;

public class JobApplicationCreateDTO {
    
    private String companyName;
    private String position;
    private LocalDate dateApplied;
    private String notes;

    public JobApplicationCreateDTO() {
    }

    public JobApplicationCreateDTO(String companyName, String position, LocalDate dateApplied, String notes) {
        this.companyName = companyName;
        this.position = position;
        this.dateApplied = dateApplied;
        this.notes = notes;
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
