package com.example.jobtrackerservice.dto.response;

import com.example.jobtrackerservice.enums.InterviewType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InterviewScheduleResponse {

    private Long id;
    private LocalDateTime interviewDateTime;
    private InterviewType interviewType;
    private String notes;
    private Boolean reminderEnabled;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

