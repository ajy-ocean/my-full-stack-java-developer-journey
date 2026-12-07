package com.springbootlearning.employeemanagement.repository;

import java.util.List;

import com.springbootlearning.employeemanagement.model.Employee;

public interface EmployeeRepository {

    void addEmployee(Employee employee);

    Employee findEmployeeById(int id);

    List<Employee> findAllEmployees();
}
