package com.springbootlearning.employeemanagement;

import com.springbootlearning.employeemanagement.service.EmployeeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EmployeeManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementApplication.class, args);
	}

//    @Bean
//    CommandLineRunner run(EmployeeService employeeService) {
//        return args -> {
//          employeeService.displayPaymentInfo();
//        };
//    }

}
