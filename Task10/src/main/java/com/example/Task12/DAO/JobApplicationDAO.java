package com.example.Task12.DAO;

import org.springframework.stereotype.Repository;
import com.example.Task12.Entity.JobApplication;
import com.example.Task12.Repository.JobApplicationRepository;
import java.util.List;
import java.util.Optional;

@Repository
public class JobApplicationDAO {
    private final JobApplicationRepository repository;

    public JobApplicationDAO(JobApplicationRepository repository) {
        this.repository=repository;
    }

    public JobApplication save(JobApplication application) {
        return repository.save(application);
    }

    public List<JobApplication> findAll() {
        return repository.findAll();
    }

    public Optional<JobApplication> findById(int id) {
        return repository.findById(id);
    }

    public void delete(JobApplication application) {
        repository.delete(application);
    }

    public List<JobApplication> findByJobRole(String jobRole) {
        return repository.findByJobRole(jobRole);
    }

    public List<JobApplication> findByQualification(String qualification) {
        return repository.findByQualification(qualification);
    }

    public List<JobApplication> findByExperienceGreaterThan(int experience) {
        return repository.findByExperienceGreaterThan(experience);
    }
}