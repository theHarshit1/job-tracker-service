package com.example.jobtrackerservice.mapper;

import com.example.jobtrackerservice.dto.request.RecruiterRequest;
import com.example.jobtrackerservice.dto.response.RecruiterResponse;
import com.example.jobtrackerservice.entity.Recruiter;
import org.springframework.stereotype.Component;

@Component
public class RecruiterMapper {

    public Recruiter toEntity(RecruiterRequest request) {
        return Recruiter.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .linkedinProfile(request.getLinkedinProfile())
                .build();
    }

    public Recruiter toEntity(RecruiterRequest request, Recruiter existing) {
        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setPhoneNumber(request.getPhoneNumber());
        existing.setLinkedinProfile(request.getLinkedinProfile());
        return existing;
    }

    public RecruiterResponse toResponse(Recruiter entity) {
        if (entity == null) {
            return null;
        }
        return RecruiterResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .phoneNumber(entity.getPhoneNumber())
                .linkedinProfile(entity.getLinkedinProfile())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}

