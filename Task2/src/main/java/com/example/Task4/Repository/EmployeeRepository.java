package com.example.Task4.Repository;

import com.example.Task4.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndEmployeeIdNot(String email,int employeeId);
    List<Employee> findByDepartment(String department);
    List<Employee> findBySalaryGreaterThan(double salary);
}