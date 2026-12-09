package com.example.Task3.DAO;

import com.example.Task3.Entity.Student;
import com.example.Task3.Repository.StudentRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentDAO {
    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository=repository;
    }

    public Student save(Student student) {
        return repository.save(student);
    }

    public List<Student> findAll() {
        return repository.findAll();
    }

    public Optional<Student> findById(int id) {
        return repository.findById(id);
    }

    public void delete(Student student) {
        repository.delete(student);
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    public boolean existsByEmailAndStudentIdNot(String email,int id) {
        return repository.existsByEmailAndStudentIdNot(email,id);
    }

    public List<Student> findByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    public List<Student> findByPercentageGreaterThan(double percentage) {
        return repository.findByPercentageGreaterThan(percentage);
    }
}