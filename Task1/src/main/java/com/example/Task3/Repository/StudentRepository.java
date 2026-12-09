package com.example.Task3.Repository;

import com.example.Task3.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndStudentIdNot(String email,int studentId);
    List<Student> findByDepartment(String department);
    List<Student> findByPercentageGreaterThan(double percentage);
}