package com.example.Task3.Service;

import com.example.Task3.DAO.StudentDAO;
import com.example.Task3.Entity.Student;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao=dao;
    }

    public Student addStudent(Student student) {
        if(dao.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }
        return dao.save(student);
    }

    public List<Student> getAllStudents() {
        return dao.findAll();
    }

    public Student getStudentById(int id) {
        return dao.findById(id).orElse(null);
    }

    public Student updateStudent(int id,Student student) {
        Student existing=dao.findById(id).orElse(null);

        if(existing==null) {
            return null;
        }

        if(dao.existsByEmailAndStudentIdNot(student.getEmail(),id)) {
            throw new IllegalArgumentException("Email already registered");
        }

        student.setStudentId(id);
        return dao.save(student);
    }

    public boolean deleteStudent(int id) {
        Student student=dao.findById(id).orElse(null);

        if(student==null) {
            return false;
        }

        dao.delete(student);
        return true;
    }

    public List<Student> getStudentsByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    public List<Student> getStudentsAbove75() {
        return dao.findByPercentageGreaterThan(75);
    }
}