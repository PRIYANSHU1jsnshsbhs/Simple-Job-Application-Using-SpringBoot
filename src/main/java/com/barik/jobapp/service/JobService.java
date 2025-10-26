package com.barik.jobapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.barik.jobapp.model.JobPost;
import com.barik.jobapp.repo.JobRepo;

@Service
public class JobService {
    
    @Autowired
    private JobRepo repo;

    public void addJob(JobPost jobPost) {
        // Business logic to add a job post
        repo.addJob(jobPost);
    }

    public List<JobPost> getAllJobs() {
        // Business logic to retrieve all job posts
        return repo.getAllJobs();
    }

}
