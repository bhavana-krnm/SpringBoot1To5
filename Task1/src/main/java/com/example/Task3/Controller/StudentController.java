package com.example.Task3.Controller;

import com.example.Task3.Entity.Student;
import com.example.Task3.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service=service;
    }

    @PostMapping
    public ResponseEntity<?> addStudent(@RequestBody Student student) {
        try {
            return ResponseEntity.ok(service.addStudent(student));
        }
        catch(IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {
        Student student=service.getStudentById(id);

        if(student==null) {
            return ResponseEntity.status(404).body("Student ID not found");
        }

        return ResponseEntity.ok(student);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable int id,@RequestBody Student student) {
        try {
            Student updated=service.updateStudent(id,student);

            if(updated==null) {
                return ResponseEntity.status(404).body("Student ID not found");
            }

            return ResponseEntity.ok(updated);
        }
        catch(IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id) {
        if(!service.deleteStudent(id)) {
            return ResponseEntity.status(404).body("Student ID not found");
        }

        return ResponseEntity.ok("Student deleted successfully");
    }

    @GetMapping("/department/{department}")
    public List<Student> getStudentsByDepartment(@PathVariable String department) {
        return service.getStudentsByDepartment(department);
    }

    @GetMapping("/percentage/above75")
    public List<Student> getStudentsAbove75() {
        return service.getStudentsAbove75();
    }
}