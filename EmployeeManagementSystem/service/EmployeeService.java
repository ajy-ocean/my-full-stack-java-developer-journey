package service;

import model.Employee;
import model.EmploymentStatus;
import exception.EmployeeAlreadyExistsException;
import exception.EmployeeNotFoundException;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class EmployeeService {

    private final Map<Integer, Employee> employees =
            new HashMap<>();

    // PART 2: CRUD OPERATIONS

    public void addEmployee(Employee employee) {

        Objects.requireNonNull(
                employee, "Employee cannot be null.");

        if (employees.containsKey(employee.getId())) {
            throw new EmployeeAlreadyExistsException(
                    "Employee ID already exists: "
                            + employee.getId());
        }

        employees.put(employee.getId(), employee);
    }

    public Optional<Employee> findEmployeeById(int id) {
        return Optional.ofNullable(employees.get(id));
    }

    public void updateEmployee(int id, Employee employee) {

        Objects.requireNonNull(
                employee, "Employee cannot be null.");

        if (!employees.containsKey(id)) {
            throw new EmployeeNotFoundException(
                    "Employee not found with ID: " + id);
        }

        if (employee.getId() != id) {
            throw new IllegalArgumentException(
                    "Updated employee ID must match existing ID.");
        }

        employees.put(id, employee);
    }

    public void deleteEmployee(int id) {

        if (employees.remove(id) == null) {
            throw new EmployeeNotFoundException(
                    "Cannot delete. Employee not found: " + id);
        }
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees.values());
    }

    public int getEmployeeCount() {
        return employees.size();
    }

    // PART 4: STREAM API AND COLLECTORS

    public List<Employee> getEmployeesByDepartment(
            String department) {

        Objects.requireNonNull(department,
                "Department cannot be null.");

        return employees.values()
                .stream()
                .filter(employee ->
                        employee.getDepartment()
                                .equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    public List<Employee> getEmployeesAboveSalary(
            double salary) {

        return employees.values()
                .stream()
                .filter(employee ->
                        employee.getSalary() > salary)
                .collect(Collectors.toList());
    }

    public List<Employee> sortEmployeesBySalary() {

        return employees.values()
                .stream()
                .sorted(Comparator.comparingDouble(
                        Employee::getSalary).reversed())
                .collect(Collectors.toList());
    }

    public Map<String, Long> getDepartmentEmployeeCount() {

        return employees.values()
                .stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        TreeMap::new,
                        Collectors.counting()));
    }

    public Map<String, Double> getAverageSalaryByDepartment() {

        return employees.values()
                .stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        TreeMap::new,
                        Collectors.averagingDouble(
                                Employee::getSalary)));
    }

    public Optional<Employee> getHighestPaidEmployee() {

        return employees.values()
                .stream()
                .max(Comparator.comparingDouble(
                        Employee::getSalary));
    }

    public long getActiveEmployeeCount() {

        return employees.values()
                .stream()
                .filter(employee ->
                        employee.getStatus()
                                == EmploymentStatus.ACTIVE)
                .count();
    }

    public List<Employee> getEmployeesJoinedAfter(
            LocalDate date) {

        Objects.requireNonNull(date,
                "Date cannot be null.");

        return employees.values()
                .stream()
                .filter(employee ->
                        employee.getJoiningDate()
                                .isAfter(date))
                .collect(Collectors.toList());
    }

    // BONUS: CSV EXPORT

    public void exportEmployeesToCSV(String fileName)
            throws IOException {

        List<String> lines = new ArrayList<>();

        lines.add("ID,Name,Department,Salary,JoiningDate,Status");

        for (Employee employee : getAllEmployees()) {

            String line =
                    employee.getId() + "," +
                            escapeCSV(employee.getName()) + "," +
                            escapeCSV(employee.getDepartment()) + "," +
                            employee.getSalary() + "," +
                            employee.getJoiningDate() + "," +
                            employee.getStatus();

            lines.add(line);
        }

        Files.write(
                Path.of(fileName),
                lines,
                StandardCharsets.UTF_8
        );
    }

    private String escapeCSV(String value) {

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
