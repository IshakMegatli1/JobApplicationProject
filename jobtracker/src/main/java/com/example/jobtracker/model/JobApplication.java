package com.example.jobtracker.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "job_applications")
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String companyName;
    
    @Column(nullable = false)
    private String position;
    
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;
    
    private LocalDate dateApplied;
    
    @Column(length = 1000)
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
