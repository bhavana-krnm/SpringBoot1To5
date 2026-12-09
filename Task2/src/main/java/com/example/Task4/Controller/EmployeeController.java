package com.example.Task4.Controller;

import com.example.Task4.Entity.Employee;
import com.example.Task4.Service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service=service;
    }

    @PostMapping
    public ResponseEntity<?> addEmployee(@RequestBody Employee employee) {
        try {
            return ResponseEntity.ok(service.addEmployee(employee));
        }
        catch(IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable int id) {
        Employee employee=service.getEmployeeById(id);

        if(employee==null) {
            return ResponseEntity.status(404).body("Employee ID not found");
        }

        return ResponseEntity.ok(employee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable int id,@RequestBody Employee employee) {
        try {
            Employee updated=service.updateEmployee(id,employee);

            if(updated==null) {
                return ResponseEntity.status(404).body("Employee ID not found");
            }

            return ResponseEntity.ok(updated);
        }
        catch(IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable int id) {
        if(!service.deleteEmployee(id)) {
            return ResponseEntity.status(404).body("Employee ID not found");
        }

        return ResponseEntity.ok("Employee deleted successfully");
    }

    @GetMapping("/department/{department}")
    public List<Employee> getEmployeesByDepartment(@PathVariable String department) {
        return service.getEmployeesByDepartment(department);
    }

    @GetMapping("/salary/above50000")
    public List<Employee> getEmployeesAbove50000() {
        return service.getEmployeesAbove50000();
    }

    @PatchMapping("/{id}/salary")
    public ResponseEntity<?> updateSalary(@PathVariable int id,@RequestBody Map<String,Double> data) {
        Employee employee=service.updateSalary(id,data.get("salary"));

        if(employee==null) {
            return ResponseEntity.status(404).body("Employee ID not found");
        }

        return ResponseEntity.ok(employee);
    }
}