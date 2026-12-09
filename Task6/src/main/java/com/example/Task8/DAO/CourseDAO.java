package com.example.Task8.DAO;

import com.example.Task8.Entity.Course;
import com.example.Task8.Repository.CourseRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseDAO {
    private final CourseRepository repository;

    public CourseDAO(CourseRepository repository){
        this.repository=repository;
    }

    public Course save(Course course){
        return repository.save(course);
    }

    public List<Course> findAll(){
        return repository.findAll();
    }

    public Optional<Course> findById(int id){
        return repository.findById(id);
    }

    public void delete(Course course){
        repository.delete(course);
    }

    public List<Course> findByTrainerName(String name){
        return repository.findByTrainerName(name);
    }

    public List<Course> findByCourseMode(String mode){
        return repository.findByCourseMode(mode);
    }

    public List<Course> findByFeeLessThan(double fee){
        return repository.findByFeeLessThan(fee);
    }
}