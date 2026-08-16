package com.example.jobtrackerservice.service;

import com.example.jobtrackerservice.dto.request.InterviewScheduleRequest;
import com.example.jobtrackerservice.dto.response.InterviewScheduleResponse;

import java.util.List;

public interface InterviewScheduleService {

    InterviewScheduleResponse createInterview(Long jobId, InterviewScheduleRequest request);

    List<InterviewScheduleResponse> getInterviewsByJobId(Long jobId);

    InterviewScheduleResponse getInterviewById(Long interviewId);

    InterviewScheduleResponse updateInterview(Long interviewId, InterviewScheduleRequest request);

    void deleteInterview(Long interviewId);
}

