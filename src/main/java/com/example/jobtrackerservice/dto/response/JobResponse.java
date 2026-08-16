package com.example.jobtrackerservice.dto.response;

import com.example.jobtrackerservice.enums.JobStatus;
import com.example.jobtrackerservice.enums.CurrencyType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobResponse {

    private Long id;
    private String company;
    private String role;
    private String source;
    private JobStatus status;
    private LocalDate appliedDate;
    private String location;
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private CurrencyType currency;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

