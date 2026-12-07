package com.springbootlearning.employeemanagement.runner;

import com.springbootlearning.employeemanagement.model.Employee;
import com.springbootlearning.employeemanagement.service.EmployeeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmployeeRunner implements CommandLineRunner {

    private final EmployeeService employeeService;

    public EmployeeRunner(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Override
    public void run(String... args) {
        System.out.println();
        System.out.println("========== EMPLOYEE MANAGEMENT ==========");

        // Register employees
        System.out.println("\nRegistering employees...\n");

        Employee employee1 = new Employee(101, "Rahul", "IT", 50000);

        Employee employee2 = new Employee(102, "Priya", "HR", 45000);

        Employee employee3 = new Employee(103, "Amit", "Finance", 60000);

        employeeService.registerEmployee(employee1);
        System.out.println("Employee registered successfully");

        employeeService.registerEmployee(employee2);
        System.out.println("Employee registered successfully");

        employeeService.registerEmployee(employee3);
        System.out.println("Employee registered successfully");

        // Display all employees
        System.out.println("\n========== ALL EMPLOYEES ==========\n");

        List<Employee> employees =
                employeeService.getAllEmployees();

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        // Search employee
        System.out.println("\n========== SEARCH EMPLOYEE ==========\n");

        int searchId = 101;

        Employee foundEmployee = employeeService.getEmployeeById(searchId);

        if (foundEmployee != null) {

            System.out.println(
                    "Employee found: " + foundEmployee.getName()
            );
        } else {
            System.out.println(
                    "Employee with ID " + searchId + " does not exist."
            );
        }

        // Search for a missing employee
        System.out.println("\n========== SEARCH MISSING EMPLOYEE ==========\n");

        int missingId = 999;

        Employee missingEmployee = employeeService.getEmployeeById(missingId);

        if (missingEmployee != null) {
            System.out.println(
                    "Employee found: " + missingEmployee.getName()
            );
        } else {
            System.out.println(
                    "Employee with ID " + missingId + " does not exist."
            );
        }

        System.out.println("\n========== APPLICATION COMPLETED ==========");

    }
}
