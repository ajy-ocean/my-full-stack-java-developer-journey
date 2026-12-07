package com.springbootlearning.employeemanagement.service;

import com.springbootlearning.employeemanagement.model.Employee;
import com.springbootlearning.employeemanagement.repository.EmployeeRepository;
import com.springbootlearning.employeemanagement.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void registerEmployee(Employee employee) {
        employeeRepository.addEmployee(employee);
    }

    public Employee getEmployeeById(int id) {
        return employeeRepository.findEmployeeById(id);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAllEmployees();
    }

//    private final PaymentRepository paymentRepository;
//
//    public EmployeeService (
//            @Qualifier("employeeRepositoryImpl")
//            PaymentRepository paymentRepository
//    ) {
//        this.paymentRepository = paymentRepository;
//    }
//
//    public void displayPaymentInfo() {
//        paymentRepository.pay();
//    }
}
