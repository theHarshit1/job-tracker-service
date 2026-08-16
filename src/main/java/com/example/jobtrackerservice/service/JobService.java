package com.example.jobtrackerservice.service;

import com.example.jobtrackerservice.dto.request.CreateJobRequest;
import com.example.jobtrackerservice.dto.request.UpdateJobRequest;
import com.example.jobtrackerservice.dto.response.JobResponse;
import com.example.jobtrackerservice.dto.response.JobDetailsResponse;
import com.example.jobtrackerservice.enums.JobStatus;

import java.util.List;

public interface JobService {

    JobResponse createJob(CreateJobRequest request);

    List<JobResponse> getAllJobs();

    JobResponse getJobById(Long id);

    JobDetailsResponse getJobDetails(Long id);

    JobResponse updateJob(Long id, UpdateJobRequest request);

    void deleteJob(Long id);

    JobResponse updateJobStatus(Long id, JobStatus newStatus);
}

