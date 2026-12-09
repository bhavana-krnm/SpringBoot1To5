package com.example.Task12.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.Task12.Entity.JobApplication;
import com.example.Task12.Service.JobApplicationService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {
    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service=service;
    }

    @PostMapping
    public JobApplication addApplication(@RequestBody JobApplication application) {
        return service.addApplication(application);
    }

    @GetMapping
    public List<JobApplication> getAllApplications() {
        return service.getAllApplications();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getApplicationById(@PathVariable int id) {
        JobApplication application=service.getApplicationById(id);
        if(application==null) {
            return ResponseEntity.status(404).body("Application not found");
        }
        return ResponseEntity.ok(application);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateApplication(@PathVariable int id,@RequestBody JobApplication application) {
        JobApplication updated=service.updateApplication(id,application);
        if(updated==null) {
            return ResponseEntity.status(404).body("Application not found");
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteApplication(@PathVariable int id) {
        if(!service.deleteApplication(id)) {
            return ResponseEntity.status(404).body("Application not found");
        }
        return ResponseEntity.ok("Application deleted successfully");
    }

    @GetMapping("/role/{jobRole}")
    public List<JobApplication> getByJobRole(@PathVariable String jobRole) {
        return service.getByJobRole(jobRole);
    }

    @GetMapping("/qualification/{qualification}")
    public List<JobApplication> getByQualification(@PathVariable String qualification) {
        return service.getByQualification(qualification);
    }

    @GetMapping("/experience/above2")
    public List<JobApplication> getExperiencedCandidates() {
        return service.getExperiencedCandidates();
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable int id,@RequestBody Map<String,String> body) {
        try {
            JobApplication updated=service.updateStatus(id,body.get("applicationStatus"));
            if(updated==null) {
                return ResponseEntity.status(404).body("Application not found");
            }
            return ResponseEntity.ok(updated);
        } catch(IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}