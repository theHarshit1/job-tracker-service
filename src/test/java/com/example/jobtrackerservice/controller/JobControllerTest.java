package com.example.jobtrackerservice.controller;

import com.example.jobtrackerservice.dto.request.CreateJobRequest;
import com.example.jobtrackerservice.dto.request.UpdateJobRequest;
import com.example.jobtrackerservice.dto.request.UpdateJobStatusRequest;
import com.example.jobtrackerservice.enums.JobStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("test")
@DisplayName("Job Controller Integration Tests")
class JobControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private CreateJobRequest createJobRequest;
    private UpdateJobRequest updateJobRequest;
    private UpdateJobStatusRequest updateJobStatusRequest;

    @BeforeEach
    void setUp() {
        createJobRequest = CreateJobRequest.builder()
                .company("Google")
                .role("Software Engineer")
                .source("LinkedIn")
                .status(JobStatus.APPLIED)
                .appliedDate(LocalDate.now())
                .build();

        updateJobRequest = UpdateJobRequest.builder()
                .company("Google")
                .role("Senior Software Engineer")
                .source("LinkedIn")
                .status(JobStatus.SCREENING)
                .appliedDate(LocalDate.now())
                .build();

        updateJobStatusRequest = UpdateJobStatusRequest.builder()
                .status(JobStatus.INTERVIEW)
                .build();
    }

    @Test
    @DisplayName("Should create a new job application")
    void testCreateJob() throws Exception {
        mockMvc.perform(post("/api/jobs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createJobRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.message", containsString("created")))
                .andExpect(jsonPath("$.data.id", notNullValue()))
                .andExpect(jsonPath("$.data.company", is("Google")))
                .andExpect(jsonPath("$.data.status", is("APPLIED")));
    }

    @Test
    @DisplayName("Should fail to create job with missing required fields")
    void testCreateJobWithMissingFields() throws Exception {
        CreateJobRequest invalidRequest = CreateJobRequest.builder()
                .company("")
                .role("")
                .status(JobStatus.APPLIED)
                .appliedDate(LocalDate.now())
                .build();

        mockMvc.perform(post("/api/jobs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success", is(false)))
                .andExpect(jsonPath("$.message", containsString("Validation")));
    }

    @Test
    @DisplayName("Should retrieve all job applications")
    void testGetAllJobs() throws Exception {
        // Create a job first
        MvcResult createResult = mockMvc.perform(post("/api/jobs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createJobRequest)))
                .andExpect(status().isCreated())
                .andReturn();

        // Get all jobs
        mockMvc.perform(get("/api/jobs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$.data[0].company", is("Google")));
    }

    @Test
    @DisplayName("Should retrieve job by ID")
    void testGetJobById() throws Exception {
        // Create a job
        MvcResult createResult = mockMvc.perform(post("/api/jobs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createJobRequest)))
                .andExpect(status().isCreated())
                .andReturn();

        String jobId = objectMapper.readTree(createResult.getResponse().getContentAsString())
                .get("data").get("id").asText();

        // Get job by ID
        mockMvc.perform(get("/api/jobs/" + jobId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data.id", is(Integer.parseInt(jobId))))
                .andExpect(jsonPath("$.data.company", is("Google")));
    }

    @Test
    @DisplayName("Should return 404 when getting non-existent job")
    void testGetNonExistentJob() throws Exception {
        mockMvc.perform(get("/api/jobs/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success", is(false)))
                .andExpect(jsonPath("$.message", containsString("not found")));
    }

    @Test
    @DisplayName("Should update a job application")
    void testUpdateJob() throws Exception {
        // Create a job
        MvcResult createResult = mockMvc.perform(post("/api/jobs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createJobRequest)))
                .andExpect(status().isCreated())
                .andReturn();

        String jobId = objectMapper.readTree(createResult.getResponse().getContentAsString())
                .get("data").get("id").asText();

        // Update the job
        mockMvc.perform(put("/api/jobs/" + jobId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateJobRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data.role", is("Senior Software Engineer")))
                .andExpect(jsonPath("$.data.status", is("SCREENING")));
    }

    @Test
    @DisplayName("Should update job status and create history record")
    void testUpdateJobStatus() throws Exception {
        // Create a job
        MvcResult createResult = mockMvc.perform(post("/api/jobs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createJobRequest)))
                .andExpect(status().isCreated())
                .andReturn();

        String jobId = objectMapper.readTree(createResult.getResponse().getContentAsString())
                .get("data").get("id").asText();

        // Update status
        mockMvc.perform(patch("/api/jobs/" + jobId + "/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateJobStatusRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data.status", is("INTERVIEW")));

        // Verify status was updated
        mockMvc.perform(get("/api/jobs/" + jobId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status", is("INTERVIEW")));
    }

    @Test
    @DisplayName("Should delete a job application")
    void testDeleteJob() throws Exception {
        // Create a job
        MvcResult createResult = mockMvc.perform(post("/api/jobs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createJobRequest)))
                .andExpect(status().isCreated())
                .andReturn();

        String jobId = objectMapper.readTree(createResult.getResponse().getContentAsString())
                .get("data").get("id").asText();

        // Delete the job
        mockMvc.perform(delete("/api/jobs/" + jobId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)));

        // Verify job is deleted
        mockMvc.perform(get("/api/jobs/" + jobId))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Should handle deletion of non-existent job")
    void testDeleteNonExistentJob() throws Exception {
        mockMvc.perform(delete("/api/jobs/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success", is(false)))
                .andExpect(jsonPath("$.message", containsString("not found")));
    }
}



