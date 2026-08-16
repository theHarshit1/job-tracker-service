package com.example.jobtrackerservice.dto.request;

import com.example.jobtrackerservice.enums.InterviewType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InterviewScheduleRequest {

    @NotNull(message = "Interview date time is required")
    private LocalDateTime interviewDateTime;

    @NotNull(message = "Interview type is required")
    private InterviewType interviewType;

    private String notes;

    @Builder.Default
    private Boolean reminderEnabled = true;
}

