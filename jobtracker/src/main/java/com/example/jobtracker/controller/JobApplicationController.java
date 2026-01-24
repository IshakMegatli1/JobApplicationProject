package com.example.jobtracker.controller;

import com.example.jobtracker.dto.JobApplicationCreateDTO;
import com.example.jobtracker.dto.JobApplicationMapper;
import com.example.jobtracker.dto.JobApplicationResponseDTO;
import com.example.jobtracker.dto.JobApplicationUpdateDTO;
import com.example.jobtracker.model.JobApplication;
import com.example.jobtracker.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    // GET all applications
    @GetMapping
    public List<JobApplicationResponseDTO> getAllApplications() {
        return jobApplicationService.getAllApplications()
                .stream()
                .map(JobApplicationMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // GET application by ID
    @GetMapping("/{id}")
    public ResponseEntity<JobApplicationResponseDTO> getApplicationById(@PathVariable Long id) {
        return jobApplicationService.getApplicationById(id)
                .map(JobApplicationMapper::toResponseDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - Create new application
    @PostMapping
    public ResponseEntity<JobApplicationResponseDTO> createApplication(@RequestBody JobApplicationCreateDTO dto) {
        JobApplication application = jobApplicationService.addApplication(
                dto.getCompanyName(),
                dto.getPosition(),
                dto.getDateApplied(),
                dto.getNotes()
        );
        JobApplicationResponseDTO response = JobApplicationMapper.toResponseDTO(application);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // PUT - Update application (status and/or notes)
    @PutMapping("/{id}")
    public ResponseEntity<JobApplicationResponseDTO> updateApplication(
            @PathVariable Long id, 
            @RequestBody JobApplicationUpdateDTO dto) {
        
        return jobApplicationService.getApplicationById(id)
                .map(app -> {
                    if (dto.getStatus() != null) {
                        app.setStatus(dto.getStatus());
                    }
                    if (dto.getNotes() != null) {
                        app.setNotes(dto.getNotes());
                    }
                    return ResponseEntity.ok(JobApplicationMapper.toResponseDTO(app));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE application
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) {
        boolean deleted = jobApplicationService.deleteApplication(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
