package com.example.Task8.Controller;

import com.example.Task8.Entity.Course;
import com.example.Task8.Service.CourseService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;

    public CourseController(CourseService service){
        this.service=service;
    }

    @PostMapping
    public Course addCourse(@RequestBody Course course){
        return service.addCourse(course);
    }

    @GetMapping
    public List<Course> getAllCourses(){
        return service.getAllCourses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable int id){
        Course course=service.getCourseById(id);
        if(course==null)return ResponseEntity.notFound().build();
        return ResponseEntity.ok(course);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable int id,@RequestBody Course course){
        Course updated=service.updateCourse(id,course);
        if(updated==null)return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable int id){
        if(!service.deleteCourse(id))
            return ResponseEntity.status(404).body("Course not found");
        return ResponseEntity.ok("Course deleted successfully");
    }

    @GetMapping("/trainer/{name}")
    public List<Course> getByTrainer(@PathVariable String name){
        return service.getByTrainer(name);
    }

    @GetMapping("/mode/{mode}")
    public List<Course> getByMode(@PathVariable String mode){
        return service.getByMode(mode);
    }

    @GetMapping("/fee/below10000")
    public List<Course> getCoursesBelowFee(){
        return service.getCoursesBelowFee();
    }

    @PutMapping("/{id}/fee-duration")
    public ResponseEntity<Course> updateFeeAndDuration(
            @PathVariable int id,@RequestBody Map<String,Object> body){
        double fee=Double.parseDouble(body.get("fee").toString());
        int duration=Integer.parseInt(body.get("duration").toString());

        Course updated=service.updateFeeAndDuration(id,fee,duration);
        if(updated==null)return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }
}