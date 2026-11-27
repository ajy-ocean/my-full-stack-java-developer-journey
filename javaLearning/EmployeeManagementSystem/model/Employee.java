package model;

import java.time.LocalDate;
import java.util.Objects;

public class Employee {

    private final int id;
    private String name;
    private String department;
    private double salary;
    private LocalDate joiningDate;
    private EmploymentStatus status;

    public Employee(int id, String name, String department,
                    double salary, LocalDate joiningDate,
                    EmploymentStatus status) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Employee ID must be positive.");
        }

        this.id = id;
        setName(name);
        setDepartment(department);
        setSalary(salary);
        setJoiningDate(joiningDate);
        setStatus(status);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Employee name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException(
                    "Department cannot be empty.");
        }
        this.department = department.trim();
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException(
                    "Salary must be a valid non-negative number.");
        }
        this.salary = salary;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        if (joiningDate == null) {
            throw new IllegalArgumentException(
                    "Joining date cannot be null.");
        }
        if (joiningDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Joining date cannot be in the future.");
        }
        this.joiningDate = joiningDate;
    }

    public EmploymentStatus getStatus() {
        return status;
    }

    public void setStatus(EmploymentStatus status) {
        this.status = Objects.requireNonNull(
                status, "Employment status cannot be null.");
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", joiningDate=" + joiningDate +
                ", status=" + status +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Employee)) {
            return false;
        }

        Employee employee = (Employee) obj;

        return id == employee.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
