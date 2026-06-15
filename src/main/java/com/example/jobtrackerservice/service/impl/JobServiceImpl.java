package com.example.jobtrackerservice.service.impl;

import com.example.jobtrackerservice.dto.request.CreateJobRequest;
import com.example.jobtrackerservice.dto.request.UpdateJobRequest;
import com.example.jobtrackerservice.dto.response.JobResponse;
import com.example.jobtrackerservice.entity.Job;
import com.example.jobtrackerservice.entity.JobStatusHistory;
import com.example.jobtrackerservice.enums.JobStatus;
import com.example.jobtrackerservice.exception.ResourceNotFoundException;
import com.example.jobtrackerservice.mapper.JobMapper;
import com.example.jobtrackerservice.repository.JobRepository;
import com.example.jobtrackerservice.repository.JobStatusHistoryRepository;
import com.example.jobtrackerservice.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final JobStatusHistoryRepository jobStatusHistoryRepository;
    private final JobMapper jobMapper;

    @Override
    public JobResponse createJob(CreateJobRequest request) {
        Job job = jobMapper.toEntity(request);
        Job savedJob = jobRepository.save(job);
        return jobMapper.toResponse(savedJob);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobResponse> getAllJobs() {
        return jobRepository.findAll()
                .stream()
                .map(jobMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public JobResponse getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
        return jobMapper.toResponse(job);
    }

    @Override
    public JobResponse updateJob(Long id, UpdateJobRequest request) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));

        job.setCompany(request.getCompany());
        job.setRole(request.getRole());
        job.setSource(request.getSource());

        // If status is changing, create history record
        if (!job.getStatus().equals(request.getStatus())) {
            JobStatusHistory history = JobStatusHistory.builder()
                    .job(job)
                    .oldStatus(job.getStatus())
                    .newStatus(request.getStatus())
                    .build();
            jobStatusHistoryRepository.save(history);
            job.setStatus(request.getStatus());
        }

        job.setAppliedDate(request.getAppliedDate());
        Job updatedJob = jobRepository.save(job);
        return jobMapper.toResponse(updatedJob);
    }

    @Override
    public void deleteJob(Long id) {
        if (!jobRepository.existsById(id)) {
            throw new ResourceNotFoundException("Job not found with id: " + id);
        }
        jobRepository.deleteById(id);
    }

    @Override
    public JobResponse updateJobStatus(Long id, JobStatus newStatus) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));

        if (!job.getStatus().equals(newStatus)) {
            // Create status history record
            JobStatusHistory history = JobStatusHistory.builder()
                    .job(job)
                    .oldStatus(job.getStatus())
                    .newStatus(newStatus)
                    .build();
            jobStatusHistoryRepository.save(history);

            // Update job status
            job.setStatus(newStatus);
            Job updatedJob = jobRepository.save(job);
            return jobMapper.toResponse(updatedJob);
        }

        return jobMapper.toResponse(job);
    }
}

