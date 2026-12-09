package com.example.Task12.Service;

import org.springframework.stereotype.Service;
import com.example.Task12.DAO.JobApplicationDAO;
import com.example.Task12.Entity.JobApplication;
import java.util.List;

@Service
public class JobApplicationService {
    private final JobApplicationDAO dao;

    public JobApplicationService(JobApplicationDAO dao) {
        this.dao=dao;
    }

    public JobApplication addApplication(JobApplication application) {
        return dao.save(application);
    }

    public List<JobApplication> getAllApplications() {
        return dao.findAll();
    }

    public JobApplication getApplicationById(int id) {
        return dao.findById(id).orElse(null);
    }

    public JobApplication updateApplication(int id,JobApplication application) {
        JobApplication existing=dao.findById(id).orElse(null);

        if(existing==null) {
            return null;
        }

        application.setApplicationId(id);
        return dao.save(application);
    }

    public boolean deleteApplication(int id) {
        JobApplication application=dao.findById(id).orElse(null);

        if(application==null) {
            return false;
        }

        dao.delete(application);
        return true;
    }

    public List<JobApplication> getByJobRole(String jobRole) {
        return dao.findByJobRole(jobRole);
    }

    public List<JobApplication> getByQualification(String qualification) {
        return dao.findByQualification(qualification);
    }

    public List<JobApplication> getExperiencedCandidates() {
        return dao.findByExperienceGreaterThan(2);
    }

    public JobApplication updateStatus(int id,String status) {
        JobApplication application=dao.findById(id).orElse(null);

        if(application==null) {
            return null;
        }

        if(!status.equals("SHORTLISTED") && !status.equals("REJECTED") && !status.equals("SELECTED")) {
            throw new IllegalArgumentException("Invalid application status");
        }

        application.setApplicationStatus(status);
        return dao.save(application);
    }
}