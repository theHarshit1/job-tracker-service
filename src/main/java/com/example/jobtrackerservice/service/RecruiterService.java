package com.example.jobtrackerservice.service;

import com.example.jobtrackerservice.dto.request.RecruiterRequest;
import com.example.jobtrackerservice.dto.response.RecruiterResponse;

public interface RecruiterService {

    RecruiterResponse createRecruiter(Long jobId, RecruiterRequest request);

    RecruiterResponse getRecruiterByJobId(Long jobId);

    RecruiterResponse updateRecruiter(Long jobId, RecruiterRequest request);

    void deleteRecruiter(Long jobId);
}

