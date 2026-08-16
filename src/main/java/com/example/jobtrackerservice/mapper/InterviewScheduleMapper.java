package com.example.jobtrackerservice.mapper;

import com.example.jobtrackerservice.dto.request.InterviewScheduleRequest;
import com.example.jobtrackerservice.dto.response.InterviewScheduleResponse;
import com.example.jobtrackerservice.entity.InterviewSchedule;
import org.springframework.stereotype.Component;

@Component
public class InterviewScheduleMapper {

    public InterviewSchedule toEntity(InterviewScheduleRequest request) {
        return InterviewSchedule.builder()
                .interviewDateTime(request.getInterviewDateTime())
                .interviewType(request.getInterviewType())
                .notes(request.getNotes())
                .reminderEnabled(request.getReminderEnabled())
                .build();
    }

    public InterviewSchedule toEntity(InterviewScheduleRequest request, InterviewSchedule existing) {
        existing.setInterviewDateTime(request.getInterviewDateTime());
        existing.setInterviewType(request.getInterviewType());
        existing.setNotes(request.getNotes());
        existing.setReminderEnabled(request.getReminderEnabled());
        return existing;
    }

    public InterviewScheduleResponse toResponse(InterviewSchedule entity) {
        if (entity == null) {
            return null;
        }
        return InterviewScheduleResponse.builder()
                .id(entity.getId())
                .interviewDateTime(entity.getInterviewDateTime())
                .interviewType(entity.getInterviewType())
                .notes(entity.getNotes())
                .reminderEnabled(entity.getReminderEnabled())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}

