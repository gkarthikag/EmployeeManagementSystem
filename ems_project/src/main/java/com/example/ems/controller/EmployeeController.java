package com.example.ems.controller;

import com.example.ems.entity.Employee;
import com.example.ems.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee created = service.createEmployee(employee);
        return ResponseEntity.created(URI.create("/employees/" + created.getId())).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAll() {
        return ResponseEntity.ok(service.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id) {
        return service.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody Employee employee) {
        try {
            Employee updated = service.updateEmployee(id, employee);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/department/{dept}")
    public ResponseEntity<List<Employee>> byDepartment(@PathVariable String dept) {
        return ResponseEntity.ok(service.getByDepartment(dept));
    }

    @GetMapping("/salary/{min}")
    public ResponseEntity<List<Employee>> bySalary(@PathVariable Double min) {
        return ResponseEntity.ok(service.getWithSalaryGreaterThan(min));
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<List<Employee>> searchByName(@PathVariable String name) {
        return ResponseEntity.ok(service.searchByName(name));
    }

    @GetMapping("/emails")
    public ResponseEntity<List<String>> emails() {
        return ResponseEntity.ok(service.getAllEmails());
    }

    @GetMapping("/average-salary")
    public ResponseEntity<Double> averageSalary() {
        return ResponseEntity.ok(service.getAverageSalary());
    }
}
