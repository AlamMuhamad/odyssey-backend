package com.odyssey.odyssey_academy_backend.service;

import com.odyssey.odyssey_academy_backend.entity.JobApplication;
import com.odyssey.odyssey_academy_backend.repository.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    public List<JobApplication> getAllApplications() {
        return jobApplicationRepository.findAll();
    }

    public JobApplication saveApplication(JobApplication application) {
        application.setStatus("Pending");
        return jobApplicationRepository.save(application);
    }
}