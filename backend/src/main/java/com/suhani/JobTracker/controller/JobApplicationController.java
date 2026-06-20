package com.suhani.JobTracker.controller;

import com.suhani.JobTracker.dto.JobApplicationRequest;
import com.suhani.JobTracker.model.JobApplication;
import com.suhani.JobTracker.model.User;
import com.suhani.JobTracker.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    @PostMapping
    public ResponseEntity<JobApplication> addApplication(
            @RequestBody JobApplicationRequest request,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(jobApplicationService.addApplication(request, user));
    }

    @GetMapping
    public ResponseEntity<List<JobApplication>> getApplications(
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(jobApplicationService.getUserApplications(user));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<JobApplication> updateStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(jobApplicationService.updateStatus(id, status, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApplication(
            @PathVariable Long id,
            @AuthenticationPrincipal User user) {
        jobApplicationService.deleteApplication(id, user);
        return ResponseEntity.noContent().build();
    }
}