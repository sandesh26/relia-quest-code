package com.reliaquest.api.model;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Employee {
    private String id;
    @JsonProperty("employee_name")
    private String employeeName;

    @JsonProperty("employee_salary")
    private Integer employeeSalary;

    @JsonProperty("employee_age")
    private Integer employeeAge;

    @JsonProperty("employee_title")
    private String employeeTitle;

    @JsonProperty("employee_email")
    private String employeeEmail;

    public Employee() {
    }

    public Employee(String id, String name, Integer salary, Integer age, String title, String email) {
        this.id = id;
        this.employeeName = name;
        this.employeeSalary = salary;
        this.employeeAge = age;
        this.employeeTitle = title;
        this.employeeEmail = email;
    }

    public String getId() {
        return id;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public Integer getEmployeeSalary() {
        return employeeSalary;
    }

    public Integer getEmployeeAge() {
        return employeeAge;
    }

    public String getEmployeeTitle() {
        return employeeTitle;
    }

    public String getEmployeeEmail() {
        return employeeEmail;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setEmployeeName(String name) {
        this.employeeName = name;
    }

    public void setEmployeeSalary(Integer salary) {
        this.employeeSalary = salary;
    }

    public void setEmployeeAge(Integer age) {
        this.employeeAge = age;
    }

    public void setEmployeeTitle(String title) {
        this.employeeTitle = title;
    }

    public void setEmployeeEmail(String email) {
        this.employeeEmail = email;
    }

    @Override
    public String toString() {
        return "Employee{" + "id=" + id +
                ", employeeName='" + employeeName + '\'' +
                ", employeeSalary='" + employeeSalary + '\'' +
                ", employeeAge='" + employeeAge + '\'' +
                ", employeeTitle='" + employeeTitle + '\'' +
                ", employeeEmail='" + employeeEmail + '\'' +
            '}';
    }
}