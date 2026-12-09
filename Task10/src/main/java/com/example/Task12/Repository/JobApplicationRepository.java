package com.example.Task12.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Task12.Entity.JobApplication;
import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication,Integer> {
    List<JobApplication> findByJobRole(String jobRole);
    List<JobApplication> findByQualification(String qualification);
    List<JobApplication> findByExperienceGreaterThan(int experience);
}