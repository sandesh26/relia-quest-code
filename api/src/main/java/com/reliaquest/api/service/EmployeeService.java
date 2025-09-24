package com.reliaquest.api.service;

import com.reliaquest.api.model.ApiResponse;
import com.reliaquest.api.model.DeleteObject;
import com.reliaquest.api.model.DeleteResponse;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeInput;
import java.util.List;
import java.util.stream.Collectors;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.stream.Collectors;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

@Service

public class EmployeeService {
    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    RestTemplate restTemplate = new RestTemplate();

    public List<Employee> getAllEmployees() {
        logger.info("Requesting all employees from mock API");
        ApiResponse response = restTemplate.getForObject("http://localhost:8112/api/v1/employee", ApiResponse.class);
        if (response == null || response.getData() == null) {
            logger.warn("No employees found or response is null");
            return List.of();
        }
        logger.info("Fetched all employees, count: {}", response.getData().size());
        return response.getData();
    }

    public List<Employee> getEmployeesByNameSearch(String searchString) {
        logger.info("Searching employees by name fragment: {}", searchString);
        List<Employee> employees = restTemplate.getForObject("http://localhost:8112/api/v1/employee", ApiResponse.class).getData();
        if (employees == null) {
            logger.warn("No employees found for search string: {}", searchString);
            return List.of();
        }
        List<Employee> filtered = employees.stream()
            .filter(emp -> emp.getEmployeeName() != null && emp.getEmployeeName().toLowerCase().contains(searchString.toLowerCase()))
            .collect(Collectors.toList());
        logger.info("Found {} employees matching search string '{}'", filtered.size(), searchString);
        return filtered;
    }

    public Employee getEmployeeById(String id) {
        logger.info("Fetching employee by ID: {}", id);
        List<Employee> employees = restTemplate.getForObject("http://localhost:8112/api/v1/employee", ApiResponse.class).getData();
        if (employees == null) {
            logger.warn("No employees found when searching for ID: {}", id);
            return null;
        }
        Employee found = employees.stream()
                .filter(emp -> emp.getId() != null && emp.getId().equals(id))
                .findFirst()
                .orElse(null);
        if (found != null) {
            logger.info("Employee found for ID: {}", id);
        } else {
            logger.warn("No employee found for ID: {}", id);
        }
        return found;
    }

    public Integer getHighestSalaryOfEmployees() {
        logger.info("Calculating highest salary among employees");
        List<Employee> employees = restTemplate.getForObject("http://localhost:8112/api/v1/employee", ApiResponse.class).getData();
        if (employees == null || employees.isEmpty()) {
            logger.warn("No employees found for highest salary calculation");
            return null;
        }
        Integer maxSalary = employees.stream()
            .map(Employee::getEmployeeSalary)
            .max(Integer::compareTo)
            .orElse(null);
        logger.info("Highest salary found: {}", maxSalary);
        return maxSalary;
    }

    public List<String> getTopTenHighestEarningEmployeeNames() {
        logger.info("Fetching top 10 highest earning employee names");
        List<Employee> employees = restTemplate.getForObject("http://localhost:8112/api/v1/employee", ApiResponse.class).getData();
        if (employees == null || employees.isEmpty()) {
            logger.warn("No employees found for top 10 salary calculation");
            return List.of();
        }
        List<String> topTen = employees.stream()
            .sorted((e1, e2) -> Integer.compare(e2.getEmployeeSalary(), e1.getEmployeeSalary()))
            .map(Employee::getEmployeeName)
            .limit(10)
            .collect(Collectors.toList());
        logger.info("Top 10 highest earning employee names: {}", topTen);
        return topTen;
    }

    public Employee createEmployee(EmployeeInput employeeInput) {
        logger.info("Creating employee with input: {}", employeeInput);
        try {
            ApiResponse response  = restTemplate.postForObject(
                "http://localhost:8112/api/v1/employee",
                employeeInput,
                ApiResponse.class
            );
            logger.info("Create response: {}", response);
            List<Employee> emp = response.getData();
            logger.info("Created employee: {}", emp != null && !emp.isEmpty() ? emp.get(0) : null);
            return emp.get(0);
        } catch (Exception e) {
            logger.error("Error creating employee: {}", e.getMessage(), e);
            throw e;
        }
    }

    public void deleteEmployeeById(String id) {
        logger.info("Deleting employee by ID: {}", id);
        try {
            ResponseEntity<DeleteResponse> response = restTemplate.exchange(
                "http://localhost:8112/api/v1/employee",
                HttpMethod.DELETE,
                new HttpEntity<>(new DeleteObject(id)),
                DeleteResponse.class
            );
            DeleteResponse deleteResponse = response.getBody();
            logger.info("Delete response: {}", deleteResponse);
        } catch (Exception e) {
            logger.error("Error deleting employee with ID {}: {}", id, e.getMessage(), e);
            throw e;
        }
    }
}
