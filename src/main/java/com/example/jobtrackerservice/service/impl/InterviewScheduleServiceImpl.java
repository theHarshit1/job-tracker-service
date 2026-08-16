package com.example.jobtrackerservice.service.impl;

import com.example.jobtrackerservice.dto.request.InterviewScheduleRequest;
import com.example.jobtrackerservice.dto.response.InterviewScheduleResponse;
import com.example.jobtrackerservice.entity.InterviewSchedule;
import com.example.jobtrackerservice.entity.Job;
import com.example.jobtrackerservice.exception.InterviewNotFoundException;
import com.example.jobtrackerservice.exception.ResourceNotFoundException;
import com.example.jobtrackerservice.mapper.InterviewScheduleMapper;
import com.example.jobtrackerservice.repository.InterviewScheduleRepository;
import com.example.jobtrackerservice.repository.JobRepository;
import com.example.jobtrackerservice.service.InterviewScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InterviewScheduleServiceImpl implements InterviewScheduleService {

    private final InterviewScheduleRepository interviewRepository;
    private final JobRepository jobRepository;
    private final InterviewScheduleMapper interviewMapper;

    @Override
    public InterviewScheduleResponse createInterview(Long jobId, InterviewScheduleRequest request) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));

        InterviewSchedule interview = interviewMapper.toEntity(request);
        interview.setJob(job);
        interview = interviewRepository.save(interview);

        return interviewMapper.toResponse(interview);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InterviewScheduleResponse> getInterviewsByJobId(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));

        return interviewRepository.findByJobIdOrderByInterviewDateTimeDesc(jobId)
                .stream()
                .map(interviewMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public InterviewScheduleResponse getInterviewById(Long interviewId) {
        InterviewSchedule interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new InterviewNotFoundException("Interview not found with id: " + interviewId));

        return interviewMapper.toResponse(interview);
    }

    @Override
    public InterviewScheduleResponse updateInterview(Long interviewId, InterviewScheduleRequest request) {
        InterviewSchedule interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new InterviewNotFoundException("Interview not found with id: " + interviewId));

        interview = interviewMapper.toEntity(request, interview);
        interview = interviewRepository.save(interview);

        return interviewMapper.toResponse(interview);
    }

    @Override
    public void deleteInterview(Long interviewId) {
        if (!interviewRepository.existsById(interviewId)) {
            throw new InterviewNotFoundException("Interview not found with id: " + interviewId);
        }
        interviewRepository.deleteById(interviewId);
    }
}

