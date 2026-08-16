package com.example.jobtrackerservice.service.impl;

import com.example.jobtrackerservice.dto.request.RecruiterRequest;
import com.example.jobtrackerservice.dto.response.RecruiterResponse;
import com.example.jobtrackerservice.entity.Job;
import com.example.jobtrackerservice.entity.Recruiter;
import com.example.jobtrackerservice.exception.RecruiterNotFoundException;
import com.example.jobtrackerservice.exception.ResourceNotFoundException;
import com.example.jobtrackerservice.mapper.RecruiterMapper;
import com.example.jobtrackerservice.repository.JobRepository;
import com.example.jobtrackerservice.repository.RecruiterRepository;
import com.example.jobtrackerservice.service.RecruiterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class RecruiterServiceImpl implements RecruiterService {

    private final RecruiterRepository recruiterRepository;
    private final JobRepository jobRepository;
    private final RecruiterMapper recruiterMapper;

    @Override
    public RecruiterResponse createRecruiter(Long jobId, RecruiterRequest request) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));

        Recruiter recruiter = recruiterMapper.toEntity(request);
        job.setRecruiter(recruiter);
        recruiter = recruiterRepository.save(recruiter);

        return recruiterMapper.toResponse(recruiter);
    }

    @Override
    @Transactional(readOnly = true)
    public RecruiterResponse getRecruiterByJobId(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));

        if (job.getRecruiter() == null) {
            throw new RecruiterNotFoundException("Recruiter not found for job id: " + jobId);
        }

        return recruiterMapper.toResponse(job.getRecruiter());
    }

    @Override
    public RecruiterResponse updateRecruiter(Long jobId, RecruiterRequest request) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));

        if (job.getRecruiter() == null) {
            throw new RecruiterNotFoundException("Recruiter not found for job id: " + jobId);
        }

        Recruiter recruiter = recruiterMapper.toEntity(request, job.getRecruiter());
        recruiter = recruiterRepository.save(recruiter);

        return recruiterMapper.toResponse(recruiter);
    }

    @Override
    public void deleteRecruiter(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));

        if (job.getRecruiter() == null) {
            throw new RecruiterNotFoundException("Recruiter not found for job id: " + jobId);
        }

        job.setRecruiter(null);
        jobRepository.save(job);
    }
}

