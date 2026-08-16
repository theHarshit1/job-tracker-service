package com.example.jobtrackerservice.controller;

import com.example.jobtrackerservice.dto.request.InterviewScheduleRequest;
import com.example.jobtrackerservice.dto.response.ApiResponse;
import com.example.jobtrackerservice.dto.response.InterviewScheduleResponse;
import com.example.jobtrackerservice.service.InterviewScheduleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Interviews", description = "Interview schedule management endpoints")
public class InterviewScheduleController {

    private final InterviewScheduleService interviewScheduleService;

    @PostMapping("/jobs/{jobId}/interviews")
    @Operation(summary = "Create interview schedule", description = "Creates a new interview schedule for a job")
    public ResponseEntity<ApiResponse<InterviewScheduleResponse>> createInterview(
            @PathVariable Long jobId,
            @Valid @RequestBody InterviewScheduleRequest request) {
        InterviewScheduleResponse response = interviewScheduleService.createInterview(jobId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<InterviewScheduleResponse>builder()
                        .success(true)
                        .message("Interview created successfully")
                        .data(response)
                        .build());
    }

    @GetMapping("/jobs/{jobId}/interviews")
    @Operation(summary = "Get interviews for job", description = "Retrieves all interview schedules for a specific job")
    public ResponseEntity<ApiResponse<List<InterviewScheduleResponse>>> getInterviewsByJob(
            @PathVariable Long jobId) {
        List<InterviewScheduleResponse> interviews = interviewScheduleService.getInterviewsByJobId(jobId);
        return ResponseEntity.ok(ApiResponse.<List<InterviewScheduleResponse>>builder()
                .success(true)
                .message("Interviews retrieved successfully")
                .data(interviews)
                .build());
    }

    @GetMapping("/interviews/{id}")
    @Operation(summary = "Get interview by ID", description = "Retrieves a specific interview schedule")
    public ResponseEntity<ApiResponse<InterviewScheduleResponse>> getInterview(
            @PathVariable Long id) {
        InterviewScheduleResponse response = interviewScheduleService.getInterviewById(id);
        return ResponseEntity.ok(ApiResponse.<InterviewScheduleResponse>builder()
                .success(true)
                .message("Interview retrieved successfully")
                .data(response)
                .build());
    }

    @PutMapping("/interviews/{id}")
    @Operation(summary = "Update interview schedule", description = "Updates an existing interview schedule")
    public ResponseEntity<ApiResponse<InterviewScheduleResponse>> updateInterview(
            @PathVariable Long id,
            @Valid @RequestBody InterviewScheduleRequest request) {
        InterviewScheduleResponse response = interviewScheduleService.updateInterview(id, request);
        return ResponseEntity.ok(ApiResponse.<InterviewScheduleResponse>builder()
                .success(true)
                .message("Interview updated successfully")
                .data(response)
                .build());
    }

    @DeleteMapping("/interviews/{id}")
    @Operation(summary = "Delete interview schedule", description = "Deletes an interview schedule")
    public ResponseEntity<ApiResponse<Void>> deleteInterview(@PathVariable Long id) {
        interviewScheduleService.deleteInterview(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Interview deleted successfully")
                .build());
    }
}

