package com.example.Task4.Service;

import com.example.Task4.DAO.EmployeeDAO;
import com.example.Task4.Entity.Employee;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao=dao;
    }

    public Employee addEmployee(Employee employee) {
        if(dao.existsByEmail(employee.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }
        return dao.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return dao.findAll();
    }

    public Employee getEmployeeById(int id) {
        return dao.findById(id).orElse(null);
    }

    public Employee updateEmployee(int id,Employee employee) {
        Employee existing=dao.findById(id).orElse(null);

        if(existing==null) {
            return null;
        }

        if(dao.existsByEmailAndEmployeeIdNot(employee.getEmail(),id)) {
            throw new IllegalArgumentException("Email already registered");
        }

        employee.setEmployeeId(id);
        return dao.save(employee);
    }

    public boolean deleteEmployee(int id) {
        Employee employee=dao.findById(id).orElse(null);

        if(employee==null) {
            return false;
        }

        dao.delete(employee);
        return true;
    }

    public List<Employee> getEmployeesByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    public List<Employee> getEmployeesAbove50000() {
        return dao.findBySalaryGreaterThan(50000);
    }

    public Employee updateSalary(int id,double salary) {
        Employee employee=dao.findById(id).orElse(null);

        if(employee==null) {
            return null;
        }

        employee.setSalary(salary);
        return dao.save(employee);
    }
}