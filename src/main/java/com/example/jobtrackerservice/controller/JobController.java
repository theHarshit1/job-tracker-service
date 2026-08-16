package com.example.jobtrackerservice.controller;

import com.example.jobtrackerservice.dto.request.CreateJobRequest;
import com.example.jobtrackerservice.dto.request.UpdateJobRequest;
import com.example.jobtrackerservice.dto.request.UpdateJobStatusRequest;
import com.example.jobtrackerservice.dto.response.ApiResponse;
import com.example.jobtrackerservice.dto.response.JobDetailsResponse;
import com.example.jobtrackerservice.dto.response.JobResponse;
import com.example.jobtrackerservice.service.JobService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
@Tag(name = "Jobs", description = "Job management endpoints")
public class JobController {

    private final JobService jobService;

    @PostMapping
    @Operation(summary = "Create a new job application", description = "Creates a new job application entry in the system")
    public ResponseEntity<ApiResponse<JobResponse>> createJob(@Valid @RequestBody CreateJobRequest request) {
        JobResponse response = jobService.createJob(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<JobResponse>builder()
                        .success(true)
                        .message("Job created successfully")
                        .data(response)
                        .build());
    }

    @GetMapping
    @Operation(summary = "Get all job applications", description = "Retrieves all job applications")
    public ResponseEntity<ApiResponse<List<JobResponse>>> getAllJobs() {
        List<JobResponse> jobs = jobService.getAllJobs();
        return ResponseEntity.ok(ApiResponse.<List<JobResponse>>builder()
                .success(true)
                .message("Jobs retrieved successfully")
                .data(jobs)
                .build());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get job application by ID", description = "Retrieves a specific job application by its ID")
    public ResponseEntity<ApiResponse<JobResponse>> getJobById(@PathVariable Long id) {
        JobResponse response = jobService.getJobById(id);
        return ResponseEntity.ok(ApiResponse.<JobResponse>builder()
                .success(true)
                .message("Job retrieved successfully")
                .data(response)
                .build());
    }

    @GetMapping("/{id}/details")
    @Operation(summary = "Get job details", description = "Retrieves complete job details including recruiter and interview schedules")
    public ResponseEntity<ApiResponse<JobDetailsResponse>> getJobDetails(@PathVariable Long id) {
        JobDetailsResponse response = jobService.getJobDetails(id);
        return ResponseEntity.ok(ApiResponse.<JobDetailsResponse>builder()
                .success(true)
                .message("Job details retrieved successfully")
                .data(response)
                .build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update job application", description = "Updates all fields of a job application")
    public ResponseEntity<ApiResponse<JobResponse>> updateJob(
            @PathVariable Long id,
            @Valid @RequestBody UpdateJobRequest request) {
        JobResponse response = jobService.updateJob(id, request);
        return ResponseEntity.ok(ApiResponse.<JobResponse>builder()
                .success(true)
                .message("Job updated successfully")
                .data(response)
                .build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete job application", description = "Deletes a job application from the system")
    public ResponseEntity<ApiResponse<Void>> deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Job deleted successfully")
                .build());
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update job application status", description = "Updates only the status of a job application and creates status history")
    public ResponseEntity<ApiResponse<JobResponse>> updateJobStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateJobStatusRequest request) {
        JobResponse response = jobService.updateJobStatus(id, request.getStatus());
        return ResponseEntity.ok(ApiResponse.<JobResponse>builder()
                .success(true)
                .message("Job status updated successfully")
                .data(response)
                .build());
    }
}

