package com.example.Task8.Repository;

import com.example.Task8.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course,Integer> {
    List<Course> findByTrainerName(String trainerName);
    List<Course> findByCourseMode(String courseMode);
    List<Course> findByFeeLessThan(double fee);
}