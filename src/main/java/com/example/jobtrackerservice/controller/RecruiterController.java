package com.example.jobtrackerservice.controller;

import com.example.jobtrackerservice.dto.request.RecruiterRequest;
import com.example.jobtrackerservice.dto.response.ApiResponse;
import com.example.jobtrackerservice.dto.response.RecruiterResponse;
import com.example.jobtrackerservice.service.RecruiterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
@Tag(name = "Recruiters", description = "Recruiter management endpoints")
public class RecruiterController {

    private final RecruiterService recruiterService;

    @PostMapping("/{jobId}/recruiter")
    @Operation(summary = "Create recruiter for job", description = "Creates a new recruiter for a specific job")
    public ResponseEntity<ApiResponse<RecruiterResponse>> createRecruiter(
            @PathVariable Long jobId,
            @Valid @RequestBody RecruiterRequest request) {
        RecruiterResponse response = recruiterService.createRecruiter(jobId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<RecruiterResponse>builder()
                        .success(true)
                        .message("Recruiter created successfully")
                        .data(response)
                        .build());
    }

    @GetMapping("/{jobId}/recruiter")
    @Operation(summary = "Get recruiter for job", description = "Retrieves recruiter details for a specific job")
    public ResponseEntity<ApiResponse<RecruiterResponse>> getRecruiter(@PathVariable Long jobId) {
        RecruiterResponse response = recruiterService.getRecruiterByJobId(jobId);
        return ResponseEntity.ok(ApiResponse.<RecruiterResponse>builder()
                .success(true)
                .message("Recruiter retrieved successfully")
                .data(response)
                .build());
    }

    @PutMapping("/{jobId}/recruiter")
    @Operation(summary = "Update recruiter for job", description = "Updates recruiter details for a specific job")
    public ResponseEntity<ApiResponse<RecruiterResponse>> updateRecruiter(
            @PathVariable Long jobId,
            @Valid @RequestBody RecruiterRequest request) {
        RecruiterResponse response = recruiterService.updateRecruiter(jobId, request);
        return ResponseEntity.ok(ApiResponse.<RecruiterResponse>builder()
                .success(true)
                .message("Recruiter updated successfully")
                .data(response)
                .build());
    }

    @DeleteMapping("/{jobId}/recruiter")
    @Operation(summary = "Delete recruiter for job", description = "Deletes recruiter for a specific job")
    public ResponseEntity<ApiResponse<Void>> deleteRecruiter(@PathVariable Long jobId) {
        recruiterService.deleteRecruiter(jobId);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Recruiter deleted successfully")
                .build());
    }
}

