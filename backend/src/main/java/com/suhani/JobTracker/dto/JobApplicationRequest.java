package com.suhani.JobTracker.dto;

import lombok.Data;

@Data
public class JobApplicationRequest {
    private String companyName;
    private String role;
    private String status;
    private String jobDescription;
    private String resumeText;
}