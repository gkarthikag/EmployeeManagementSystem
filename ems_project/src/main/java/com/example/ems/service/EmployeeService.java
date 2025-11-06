package com.example.ems.service;

import com.example.ems.entity.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    Employee createEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Optional<Employee> getEmployeeById(Long id);
    Employee updateEmployee(Long id, Employee employee);
    void deleteEmployee(Long id);

    // Custom queries
    List<Employee> getByDepartment(String dept);
    List<Employee> getWithSalaryGreaterThan(Double minSalary);
    List<Employee> searchByName(String name);
    List<String> getAllEmails();
    Double getAverageSalary();
}
