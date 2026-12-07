package com.springbootlearning.employeemanagement.runner;

import com.springbootlearning.employeemanagement.service.EmployeeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class BeanIdentityRunner implements CommandLineRunner {

    private final EmployeeService employeeService;
    private final ApplicationContext applicationContext;

    public BeanIdentityRunner(
            EmployeeService employeeService,
            ApplicationContext applicationContext
    ) {
        this.employeeService = employeeService;
        this.applicationContext = applicationContext;
    }

    @Override
    public void run(String... args) {
        EmployeeService anotherService =
                applicationContext.getBean(EmployeeService.class);

        System.out.println("\n========== BEAN IDENTITY TEST ==========\n");

        System.out.println(
                "Same EmployeeService object: "
                        + (employeeService == anotherService)
        );
    }

}
