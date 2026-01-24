package com.example.jobtracker.dto;

import com.example.jobtracker.model.JobApplication;

public class JobApplicationMapper {

    // Convert CreateDTO to Entity
    public static JobApplication toEntity(JobApplicationCreateDTO dto, Long id) {
        return new JobApplication(
                id,
                dto.getCompanyName(),
                dto.getPosition(),
                dto.getDateApplied(),
                dto.getNotes()
        );
    }

    // Convert Entity to ResponseDTO
    public static JobApplicationResponseDTO toResponseDTO(JobApplication entity) {
        return new JobApplicationResponseDTO(
                entity.getId(),
                entity.getCompanyName(),
                entity.getPosition(),
                entity.getStatus(),
                entity.getDateApplied(),
                entity.getNotes()
        );
    }
}
