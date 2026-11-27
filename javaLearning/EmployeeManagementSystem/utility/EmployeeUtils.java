
package utility;

import model.Employee;
import model.EmploymentStatus;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class EmployeeUtils {

    // SORT EMPLOYEES BY NAME

    public static List<Employee> sortByName(
            List<Employee> employees) {

        return employees.stream()
                .sorted(Comparator.comparing(
                        Employee::getName,
                        String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    // SORT EMPLOYEES BY SALARY

    public static List<Employee> sortBySalary(
            List<Employee> employees) {

        return employees.stream()
                .sorted(Comparator.comparingDouble(
                        Employee::getSalary).reversed())
                .collect(Collectors.toList());
    }

    // SORT EMPLOYEES BY JOINING DATE

    public static List<Employee> sortByJoiningDate(
            List<Employee> employees) {

        return employees.stream()
                .sorted(Comparator.comparing(
                        Employee::getJoiningDate))
                .collect(Collectors.toList());
    }

    // PREDICATE FOR ACTIVE EMPLOYEES

    public static Predicate<Employee> activeEmployee() {

        return employee ->
                employee.getStatus()
                        == EmploymentStatus.ACTIVE;
    }

    // PREDICATE FOR SALARY

    public static Predicate<Employee> salaryAbove(
            double amount) {

        return employee ->
                employee.getSalary() > amount;
    }

    // COMBINE PREDICATES USING AND()

    public static List<Employee> getActiveHighEarners(
            List<Employee> employees,
            double salary) {

        Predicate<Employee> active =
                activeEmployee();

        Predicate<Employee> highSalary =
                salaryAbove(salary);

        return employees.stream()
                .filter(active.and(highSalary))
                .collect(Collectors.toList());
    }
}
