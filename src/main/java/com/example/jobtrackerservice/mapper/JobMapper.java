package com.example.jobtrackerservice.mapper;

import com.example.jobtrackerservice.dto.request.CreateJobRequest;
import com.example.jobtrackerservice.dto.request.UpdateJobRequest;
import com.example.jobtrackerservice.dto.response.JobResponse;
import com.example.jobtrackerservice.entity.Job;
import org.springframework.stereotype.Component;

@Component
public class JobMapper {

    public Job toEntity(CreateJobRequest request) {
        return Job.builder()
                .company(request.getCompany())
                .role(request.getRole())
                .source(request.getSource())
                .status(request.getStatus())
                .appliedDate(request.getAppliedDate())
                .location(request.getLocation())
                .salaryMin(request.getSalaryMin())
                .salaryMax(request.getSalaryMax())
                .currency(request.getCurrency())
                .notes(request.getNotes())
                .build();
    }

    public Job toEntity(UpdateJobRequest request, Job existing) {
        existing.setCompany(request.getCompany());
        existing.setRole(request.getRole());
        existing.setSource(request.getSource());
        existing.setStatus(request.getStatus());
        existing.setAppliedDate(request.getAppliedDate());
        existing.setLocation(request.getLocation());
        existing.setSalaryMin(request.getSalaryMin());
        existing.setSalaryMax(request.getSalaryMax());
        existing.setCurrency(request.getCurrency());
        existing.setNotes(request.getNotes());
        return existing;
    }

    public JobResponse toResponse(Job entity) {
        return JobResponse.builder()
                .id(entity.getId())
                .company(entity.getCompany())
                .role(entity.getRole())
                .source(entity.getSource())
                .status(entity.getStatus())
                .appliedDate(entity.getAppliedDate())
                .location(entity.getLocation())
                .salaryMin(entity.getSalaryMin())
                .salaryMax(entity.getSalaryMax())
                .currency(entity.getCurrency())
                .notes(entity.getNotes())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}

