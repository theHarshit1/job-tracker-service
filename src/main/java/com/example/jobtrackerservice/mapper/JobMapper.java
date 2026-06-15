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
                .build();
    }

    public Job toEntity(UpdateJobRequest request) {
        return Job.builder()
                .company(request.getCompany())
                .role(request.getRole())
                .source(request.getSource())
                .status(request.getStatus())
                .appliedDate(request.getAppliedDate())
                .build();
    }

    public JobResponse toResponse(Job entity) {
        return JobResponse.builder()
                .id(entity.getId())
                .company(entity.getCompany())
                .role(entity.getRole())
                .source(entity.getSource())
                .status(entity.getStatus())
                .appliedDate(entity.getAppliedDate())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}

