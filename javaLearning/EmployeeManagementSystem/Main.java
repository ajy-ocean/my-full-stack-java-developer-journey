
import model.Employee;
import model.EmploymentStatus;

import service.EmployeeService;

import exception.EmployeeAlreadyExistsException;
import exception.EmployeeNotFoundException;

import utility.EmployeeStatistics;
import utility.EmployeeUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();

        System.out.println("======================================");
        System.out.println(" EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("======================================");

        // STEP 1: CREATE EMPLOYEES

        Employee e1 = new Employee(
                101, "Rahul Sharma", "IT",
                75000, LocalDate.of(2022, 1, 10),
                EmploymentStatus.ACTIVE);

        Employee e2 = new Employee(
                102, "Priya Patel", "HR",
                55000, LocalDate.of(2021, 5, 15),
                EmploymentStatus.ACTIVE);

        Employee e3 = new Employee(
                103, "Amit Verma", "Finance",
                85000, LocalDate.of(2020, 3, 20),
                EmploymentStatus.ACTIVE);

        Employee e4 = new Employee(
                104, "Sneha Gupta", "IT",
                95000, LocalDate.of(2019, 7, 12),
                EmploymentStatus.ON_LEAVE);

        Employee e5 = new Employee(
                105, "Karan Mehta", "Marketing",
                60000, LocalDate.of(2023, 2, 18),
                EmploymentStatus.ACTIVE);

        Employee e6 = new Employee(
                106, "Neha Singh", "HR",
                65000, LocalDate.of(2022, 8, 25),
                EmploymentStatus.INACTIVE);

        Employee e7 = new Employee(
                107, "Vikas Kumar", "Finance",
                90000, LocalDate.of(2018, 11, 5),
                EmploymentStatus.ACTIVE);

        Employee e8 = new Employee(
                108, "Anjali Desai", "IT",
                80000, LocalDate.of(2024, 1, 8),
                EmploymentStatus.ACTIVE);

        // STEP 2: ADD EMPLOYEES

        System.out.println("\n1. REGISTERING EMPLOYEES");

        service.addEmployee(e1);
        service.addEmployee(e2);
        service.addEmployee(e3);
        service.addEmployee(e4);
        service.addEmployee(e5);
        service.addEmployee(e6);
        service.addEmployee(e7);
        service.addEmployee(e8);

        System.out.println("Employees registered successfully.");

        // STEP 3: DISPLAY ALL EMPLOYEES

        System.out.println("\n2. ALL EMPLOYEES");

        service.getAllEmployees()
                .forEach(System.out::println);

        // STEP 4: SEARCH EMPLOYEE BY ID

        System.out.println("\n3. SEARCH EMPLOYEE");

        Optional<Employee> searchedEmployee =
                service.findEmployeeById(103);

        searchedEmployee.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Employee not found.")
        );

        // STEP 5: UPDATE EMPLOYEE

        System.out.println("\n4. UPDATE EMPLOYEE");

        Employee updatedEmployee = new Employee(
                103,
                "Amit Verma",
                "Finance",
                100000,
                LocalDate.of(2020, 3, 20),
                EmploymentStatus.ACTIVE
        );

        service.updateEmployee(103, updatedEmployee);

        System.out.println(
                "Employee 103 updated successfully.");

        // STEP 6: DELETE EMPLOYEE

        System.out.println("\n5. DELETE EMPLOYEE");

        service.deleteEmployee(108);

        System.out.println(
                "Employee 108 deleted successfully.");

        // STEP 7: DEPARTMENT-WISE EMPLOYEES

        System.out.println("\n6. IT DEPARTMENT EMPLOYEES");

        service.getEmployeesByDepartment("IT")
                .forEach(System.out::println);

        // STEP 8: EMPLOYEES ABOVE SALARY

        System.out.println("\n7. EMPLOYEES ABOVE 70000");

        service.getEmployeesAboveSalary(70000)
                .forEach(System.out::println);

        // STEP 9: SORT BY SALARY

        System.out.println("\n8. EMPLOYEES SORTED BY SALARY");

        service.sortEmployeesBySalary()
                .forEach(System.out::println);

        // STEP 10: DEPARTMENT EMPLOYEE COUNT

        System.out.println("\n9. DEPARTMENT-WISE EMPLOYEE COUNT");

        service.getDepartmentEmployeeCount()
                .forEach((department, count) ->
                        System.out.println(
                                department + " : " + count));

        // STEP 11: AVERAGE SALARY

        System.out.println("\n10. AVERAGE SALARY BY DEPARTMENT");

        service.getAverageSalaryByDepartment()
                .forEach((department, average) ->
                        System.out.printf(
                                "%s : %.2f%n",
                                department, average));

        // STEP 12: HIGHEST PAID EMPLOYEE

        System.out.println("\n11. HIGHEST PAID EMPLOYEE");

        service.getHighestPaidEmployee()
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println(
                                "No employees available.")
                );

        // STEP 13: ACTIVE EMPLOYEE COUNT

        System.out.println("\n12. ACTIVE EMPLOYEE COUNT");

        System.out.println(
                service.getActiveEmployeeCount());

        // STEP 14: EMPLOYEES JOINED AFTER A DATE

        System.out.println("\n13. EMPLOYEES JOINED AFTER 2022");

        service.getEmployeesJoinedAfter(
                        LocalDate.of(2022, 1, 1))
                .forEach(System.out::println);

        // STEP 15: COMPARATOR AND PREDICATE

        System.out.println("\n14. SORT EMPLOYEES BY NAME");

        EmployeeUtils.sortByName(
                        service.getAllEmployees())
                .forEach(System.out::println);

        System.out.println("\n15. SORT BY JOINING DATE");

        EmployeeUtils.sortByJoiningDate(
                        service.getAllEmployees())
                .forEach(System.out::println);

        System.out.println(
                "\n16. ACTIVE EMPLOYEES EARNING ABOVE 70000");

        EmployeeUtils.getActiveHighEarners(
                        service.getAllEmployees(), 70000)
                .forEach(System.out::println);

        // STEP 16: EXCEPTION HANDLING

        System.out.println("\n17. EXCEPTION HANDLING");

        try {

            // Attempt duplicate employee registration
            service.addEmployee(e1);

        } catch (EmployeeAlreadyExistsException exception) {

            System.out.println(
                    "Duplicate error: "
                            + exception.getMessage());
        }

        try {

            // Attempt to delete nonexistent employee
            service.deleteEmployee(999);

        } catch (EmployeeNotFoundException exception) {

            System.out.println(
                    "Not found error: "
                            + exception.getMessage());
        }

        try {

            // Attempt to update nonexistent employee
            Employee invalidUpdate = new Employee(
                    999, "Test Employee", "IT",
                    50000, LocalDate.of(2024, 1, 1),
                    EmploymentStatus.ACTIVE);

            service.updateEmployee(999, invalidUpdate);

        } catch (EmployeeNotFoundException exception) {

            System.out.println(
                    "Update error: "
                            + exception.getMessage());
        }

        // STEP 17: MULTITHREADING

        System.out.println("\n18. MULTITHREADED PROCESSING");

        EmployeeStatistics statistics =
                new EmployeeStatistics();

        try {

            statistics.processEmployees(
                    service.getAllEmployees());

        } catch (InterruptedException exception) {

            Thread.currentThread().interrupt();

            System.err.println(
                    "Employee processing was interrupted.");
        }

        // STEP 18: BONUS CSV EXPORT

        System.out.println("\n19. CSV EXPORT");

        try {

            service.exportEmployeesToCSV(
                    "employees.csv");

            System.out.println(
                    "Employee data exported to employees.csv");

        } catch (IOException exception) {

            System.err.println(
                    "CSV export failed: "
                            + exception.getMessage());
        }

        // STEP 19: FINAL EMPLOYEE COUNT

        System.out.println("\n20. FINAL EMPLOYEE COUNT");

        System.out.println(
                "Total Employees: "
                        + service.getEmployeeCount());

        System.out.println("\n======================================");
        System.out.println(" APPLICATION COMPLETED SUCCESSFULLY");
        System.out.println("======================================");
    }
}
