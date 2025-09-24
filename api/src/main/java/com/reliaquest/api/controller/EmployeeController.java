package com.reliaquest.api.controller;


import com.reliaquest.api.controller.IEmployeeController;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeInput;
import com.reliaquest.api.service.EmployeeService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/v1/employee")

public class EmployeeController implements IEmployeeController<Employee, EmployeeInput> {
    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        logger.info("REQUEST : getAllEmployees");
        try {
            List<Employee> employees = employeeService.getAllEmployees();
            logger.info("Returning {} employees", employees != null ? employees.size() : 0);
            return ResponseEntity.ok(employees);
        } catch (Exception e) {
            logger.error("Error fetching all employees: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @GetMapping("/search/{searchString}")
    public ResponseEntity<List<Employee>> getEmployeesByNameSearch(@PathVariable String searchString) {
        logger.info("REQUEST : getEmployeesByNameSearch with searchString='{}'", searchString);
        try {
            List<Employee> employees = employeeService.getEmployeesByNameSearch(searchString);
            if (employees.isEmpty()) {
                logger.warn("No employees found for searchString='{}'", searchString);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
            logger.info("Found {} employees for searchString='{}'", employees.size(), searchString);
            return ResponseEntity.ok(employees);
        } catch (Exception e) {
            logger.error("Error searching employees by name '{}': {}", searchString, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable String id) {
        logger.info("REQUEST : getEmployeeById with id='{}'", id);
        try {
            Employee employee = employeeService.getEmployeeById(id);
            if (employee == null) {
                logger.warn("No employee found for id='{}'", id);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
            logger.info("Employee found for id='{}'", id);
            return ResponseEntity.ok(employee);
        } catch (Exception e) {
            logger.error("Error fetching employee by id '{}': {}", id, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @GetMapping("/highestSalary")
    public ResponseEntity<Integer> getHighestSalaryOfEmployees() {
        logger.info("REQUEST : getHighestSalaryOfEmployees");
        try {
            Integer highestSalary = employeeService.getHighestSalaryOfEmployees();
            logger.info("Highest salary returned: {}", highestSalary);
            return ResponseEntity.ok(highestSalary);
        } catch (Exception e) {
            logger.error("Error fetching highest salary: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @GetMapping("/topTenHighestEarningEmployeeNames")
    public ResponseEntity<List<String>> getTopTenHighestEarningEmployeeNames() {
        logger.info("REQUEST : getTopTenHighestEarningEmployeeNames");
        try {
            List<String> topTenNames = employeeService.getTopTenHighestEarningEmployeeNames();
            logger.info("Returning top 10 highest earning employee names: {}", topTenNames);
            return ResponseEntity.ok(topTenNames);
        } catch (Exception e) {
            logger.error("Error fetching top 10 highest earning employee names: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody EmployeeInput employeeInput) {
        logger.info("REQUEST : createEmployee with input: {}", employeeInput);
        try {
            Employee createdEmployee = employeeService.createEmployee(employeeInput);
            logger.info("Employee created: {}", createdEmployee);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
        } catch (Exception e) {
            logger.error("Error creating employee: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable String id) {
        logger.info("REQUEST : deleteEmployeeById with id='{}'", id);
        try {
            employeeService.deleteEmployeeById(id);
            logger.info("Employee deleted successfully for id='{}'", id);
            return ResponseEntity.ok("Employee deleted successfully");
        } catch (Exception e) {
            logger.error("Error deleting employee with id '{}': {}", id, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error occurred while deleting employee");
        }
    }
}
