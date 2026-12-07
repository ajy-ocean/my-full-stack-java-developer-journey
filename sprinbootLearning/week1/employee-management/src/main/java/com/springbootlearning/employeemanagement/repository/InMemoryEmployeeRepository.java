package com.springbootlearning.employeemanagement.repository;

import com.springbootlearning.employeemanagement.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryEmployeeRepository implements EmployeeRepository {

    private final List<Employee> employees = new ArrayList<>();

    @Override
    public void addEmployee(Employee employee) {
        System.out.println("InMemoryEmployeeRepository Class");
        employees.add(employee);
    }

    @Override
    public Employee findEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    @Override
    public List<Employee> findAllEmployees() {
        return new ArrayList<>(employees);
    }
}

//@Repository
//public class InMemoryEmployeeRepository implements PaymentRepository {
//    public void pay() {
//        System.out.println("Payment using phonepe");
//    }
//}
