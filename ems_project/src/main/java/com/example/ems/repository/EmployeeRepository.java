package com.example.ems.repository;

import com.example.ems.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // 1. Find employees by department
    @Query("SELECT e FROM Employee e WHERE e.department = :dept")
    List<Employee> findByDepartment(@Param("dept") String dept);

    // 2. Find employees with salary greater than given amount
    @Query("SELECT e FROM Employee e WHERE e.salary > :minSalary")
    List<Employee> findWithSalaryGreaterThan(@Param("minSalary") Double minSalary);

    // 3. Search employees by partial name match (first or last name)
    @Query("SELECT e FROM Employee e WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(e.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> searchByNamePartial(@Param("name") String name);

    // 4. Get average salary of all employees
    @Query("SELECT AVG(e.salary) FROM Employee e")
    Double getAverageSalary();

    // 5. Fetch all employee emails
    @Query("SELECT e.email FROM Employee e")
    List<String> findAllEmails();

    // Extra examples (optional)
    @Query("SELECT e FROM Employee e WHERE e.department = :dept AND e.salary > :min")
    List<Employee> findByDepartmentAndMinSalary(@Param("dept") String dept, @Param("min") Double min);

    @Query("SELECT COUNT(e) FROM Employee e")
    Long countEmployees();
}
