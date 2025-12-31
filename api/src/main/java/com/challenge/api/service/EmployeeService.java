package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        initializeMockData();
    }

    private void initializeMockData() {
        employees.add(new EmployeeImpl(
                "John",
                "Doe",
                "john.doe@example.com",
                28,
                75000,
                "Software Engineer",
                Instant.now().minusSeconds(86400 * 365)));
        employees.add(new EmployeeImpl(
                "Jane",
                "Smith",
                "jane.smith@example.com",
                32,
                85000,
                "Product Manager",
                Instant.now().minusSeconds(86400 * 730)));
        employees.add(new EmployeeImpl(
                "Bob",
                "Johnson",
                "bob.johnson@example.com",
                45,
                95000,
                "Engineering Manager",
                Instant.now().minusSeconds(86400 * 1095)));
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public Optional<Employee> getEmployeeByUuid(UUID uuid) {
        return employees.stream().filter(e -> e.getUuid().equals(uuid)).findFirst();
    }

    public Employee createEmployee(
            String firstName,
            String lastName,
            String email,
            Integer age,
            Integer salary,
            String jobTitle,
            Instant contractHireDate) {
        Employee employee = new EmployeeImpl(
                firstName,
                lastName,
                email,
                age,
                salary,
                jobTitle,
                contractHireDate != null ? contractHireDate : Instant.now());
        employees.add(employee);
        return employee;
    }
}
