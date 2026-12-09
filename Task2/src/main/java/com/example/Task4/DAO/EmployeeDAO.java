package com.example.Task4.DAO;

import com.example.Task4.Entity.Employee;
import com.example.Task4.Repository.EmployeeRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeDAO {
    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository) {
        this.repository=repository;
    }

    public Employee save(Employee employee) {
        return repository.save(employee);
    }

    public List<Employee> findAll() {
        return repository.findAll();
    }

    public Optional<Employee> findById(int id) {
        return repository.findById(id);
    }

    public void delete(Employee employee) {
        repository.delete(employee);
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    public boolean existsByEmailAndEmployeeIdNot(String email,int id) {
        return repository.existsByEmailAndEmployeeIdNot(email,id);
    }

    public List<Employee> findByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    public List<Employee> findBySalaryGreaterThan(double salary) {
        return repository.findBySalaryGreaterThan(salary);
    }
}