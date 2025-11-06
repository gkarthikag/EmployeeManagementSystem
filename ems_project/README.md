# Employee Management System (EMS) - Spring Boot (Gradle)

## Features
- Spring Boot (Gradle)
- PostgreSQL datasource (configured in `application.yml`)
- Employee entity with fields: id, firstName, lastName, email (unique), department, salary
- Repository with JPQL queries:
  - findByDepartment
  - findWithSalaryGreaterThan
  - searchByNamePartial
  - getAverageSalary
  - findAllEmails
- Service layer and Controller exposing REST endpoints.

## Build & Run

1. Create PostgreSQL database and user (example):
   ```sql
   CREATE DATABASE emsdb;
   CREATE USER ems_user WITH ENCRYPTED PASSWORD 'ems_password';
   GRANT ALL PRIVILEGES ON DATABASE emsdb TO ems_user;
   ```

2. Update `src/main/resources/application.yml` with your DB credentials if different.

3. Build and run:
   ```
   ./gradlew bootRun
   ```
   or
   ```
   ./gradlew build
   java -jar build/libs/ems-0.0.1-SNAPSHOT.jar
   ```

## API Endpoints

- POST   /employees                -> create employee
- GET    /employees                -> get all employees
- GET    /employees/{id}           -> get by id
- PUT    /employees/{id}           -> update
- DELETE /employees/{id}           -> delete
- GET    /employees/department/{dept} -> by department
- GET    /employees/salary/{min}   -> salary > min
- GET    /employees/search/{name}  -> partial name search
- GET    /employees/emails         -> list of emails
- GET    /employees/average-salary -> average salary

## Notes
- The project uses Jakarta (`jakarta.persistence`) types which are compatible with Spring Boot 3+.
- `ddl-auto: update` is convenient for development. For production use proper migration tools like Flyway or Liquibase.
