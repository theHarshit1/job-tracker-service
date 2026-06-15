package com.example.jobtrackerservice.repository;

import com.example.jobtrackerservice.entity.Job;
import com.example.jobtrackerservice.enums.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByStatus(JobStatus status);
}

