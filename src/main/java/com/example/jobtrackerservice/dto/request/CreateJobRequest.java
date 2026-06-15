package com.example.jobtrackerservice.dto.request;

import com.example.jobtrackerservice.enums.JobStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateJobRequest {

    @NotBlank(message = "Company name is required")
    private String company;

    @NotBlank(message = "Role is required")
    private String role;

    private String source;

    @NotNull(message = "Status is required")
    private JobStatus status;

    @NotNull(message = "Applied date is required")
    private LocalDate appliedDate;
}

