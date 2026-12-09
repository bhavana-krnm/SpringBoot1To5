package com.example.Task8.Service;

import com.example.Task8.Entity.Course;
import com.example.Task8.DAO.CourseDAO;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    private final CourseDAO dao;

    public CourseService(CourseDAO dao){
        this.dao=dao;
    }

    public Course addCourse(Course course){
        return dao.save(course);
    }

    public List<Course> getAllCourses(){
        return dao.findAll();
    }

    public Course getCourseById(int id){
        return dao.findById(id).orElse(null);
    }

    public Course updateCourse(int id,Course course){
        Course existing=dao.findById(id).orElse(null);
        if(existing==null)return null;

        existing.setCourseName(course.getCourseName());
        existing.setCourseDescription(course.getCourseDescription());
        existing.setDuration(course.getDuration());
        existing.setFee(course.getFee());
        existing.setTrainerName(course.getTrainerName());
        existing.setCourseMode(course.getCourseMode());

        return dao.save(existing);
    }

    public boolean deleteCourse(int id){
        Course course=dao.findById(id).orElse(null);
        if(course==null)return false;
        dao.delete(course);
        return true;
    }

    public List<Course> getByTrainer(String name){
        return dao.findByTrainerName(name);
    }

    public List<Course> getByMode(String mode){
        return dao.findByCourseMode(mode);
    }

    public List<Course> getCoursesBelowFee(){
        return dao.findByFeeLessThan(10000);
    }

    public Course updateFeeAndDuration(int id,double fee,int duration){
        Course course=dao.findById(id).orElse(null);
        if(course==null)return null;

        course.setFee(fee);
        course.setDuration(duration);
        return dao.save(course);
    }
}