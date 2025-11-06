package com.example.ems.service.impl;

import com.example.ems.entity.Employee;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.service.EmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    @Override
    public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Optional<Employee> existing = repository.findById(id);
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("Employee with id " + id + " not found");
        }
        Employee e = existing.get();
        e.setFirstName(employee.getFirstName());
        e.setLastName(employee.getLastName());
        e.setEmail(employee.getEmail());
        e.setDepartment(employee.getDepartment());
        e.setSalary(employee.getSalary());
        return repository.save(e);
    }

    @Override
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<Employee> getByDepartment(String dept) {
        return repository.findByDepartment(dept);
    }

    @Override
    public List<Employee> getWithSalaryGreaterThan(Double minSalary) {
        return repository.findWithSalaryGreaterThan(minSalary);
    }

    @Override
    public List<Employee> searchByName(String name) {
        return repository.searchByNamePartial(name);
    }

    @Override
    public List<String> getAllEmails() {
        return repository.findAllEmails();
    }

    @Override
    public Double getAverageSalary() {
        return repository.getAverageSalary();
    }
}
