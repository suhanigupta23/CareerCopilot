package com.suhani.JobTracker.service;

import com.suhani.JobTracker.dto.JobApplicationRequest;
import com.suhani.JobTracker.model.JobApplication;
import com.suhani.JobTracker.model.User;
import com.suhani.JobTracker.repository.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    public JobApplication addApplication(JobApplicationRequest request, User user) {
        JobApplication app = new JobApplication();
        app.setCompanyName(request.getCompanyName());
        app.setRole(request.getRole());
        app.setStatus(JobApplication.Status.valueOf(request.getStatus()));
        app.setJobDescription(request.getJobDescription());
        app.setResumeText(request.getResumeText());
        app.setUser(user);
        return jobApplicationRepository.save(app);
    }

    public List<JobApplication> getUserApplications(User user) {
        return jobApplicationRepository.findByUserId(user.getId());
    }

    public JobApplication updateStatus(Long id, String status, User user) {
        JobApplication app = jobApplicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        if (!app.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        app.setStatus(JobApplication.Status.valueOf(status));
        return jobApplicationRepository.save(app);
    }

    public void deleteApplication(Long id, User user) {
        JobApplication app = jobApplicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        if (!app.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        jobApplicationRepository.delete(app);
    }
}