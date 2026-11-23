
import java.util.*;
import java.util.stream.Collectors;

class AnalyticsEmployee {

    private int id;
    private String name;
    private String department;
    private double salary;
    private int age;

    public AnalyticsEmployee(int id, String name,
                             String department,
                             double salary, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Department: " + department +
                ", Salary: " + salary +
                ", Age: " + age;
    }
}

public class Day70 {

    public static void main(String[] args) {

        List<AnalyticsEmployee> employees = Arrays.asList(

                new AnalyticsEmployee(101, "Rahul", "IT", 45000, 25),
                new AnalyticsEmployee(102, "Priya", "HR", 52000, 28),
                new AnalyticsEmployee(103, "Amit", "IT", 38000, 24),
                new AnalyticsEmployee(104, "Sneha", "Finance", 60000, 30),
                new AnalyticsEmployee(105, "Karan", "IT", 55000, 29),
                new AnalyticsEmployee(106, "Neha", "HR", 42000, 26),
                new AnalyticsEmployee(107, "Arjun", "Finance", 70000, 32),
                new AnalyticsEmployee(108, "Pooja", "IT", 30000, 23),
                new AnalyticsEmployee(109, "Vikram", "Finance", 65000, 31),
                new AnalyticsEmployee(110, "Meera", "HR", 48000, 27),
                new AnalyticsEmployee(111, "Rohan", "IT", 50000, 28),
                new AnalyticsEmployee(112, "Anjali", "Finance", 58000, 29)
        );

        // =========================================
        // PART A - GROUPING EMPLOYEES (15 MARKS)
        // =========================================

        System.out.println("\n========== PART A: GROUPING ==========");

        // 1. Group employees by department

        Map<String, List<AnalyticsEmployee>> employeesByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment
                        ));

        employeesByDepartment.forEach((department, employeeList) -> {
            System.out.println("\nDepartment: " + department);
            employeeList.forEach(System.out::println);
        });

        // 2. Group employees by age

        Map<Integer, List<AnalyticsEmployee>> employeesByAge =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getAge
                        ));

        System.out.println("\nEmployees grouped by age:");

        employeesByAge.forEach((age, employeeList) -> {
            System.out.println("\nAge: " + age);
            employeeList.forEach(System.out::println);
        });


        // =========================================
        // PART B - COUNTING (15 MARKS)
        // =========================================

        System.out.println("\n========== PART B: COUNTING ==========");

        // 1. Count employees per department

        Map<String, Long> departmentCount =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment,
                                Collectors.counting()
                        ));

        System.out.println("\nDepartment-wise employee count:");
        departmentCount.forEach((department, count) ->
                System.out.println(department + " = " + count)
        );

        // 2. Count employees per age group

        Map<Integer, Long> ageCount =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getAge,
                                Collectors.counting()
                        ));

        System.out.println("\nAge-wise employee count:");
        ageCount.forEach((age, count) ->
                System.out.println(age + " = " + count)
        );

        // 3. Count employees earning above 50000

        long highSalaryCount =
                employees.stream()
                        .filter(e -> e.getSalary() > 50000)
                        .count();

        System.out.println("\nEmployees earning above 50000: "
                + highSalaryCount);


        // =========================================
        // PART C - SALARY CALCULATIONS (20 MARKS)
        // =========================================

        System.out.println("\n========== PART C: SALARY CALCULATIONS ==========");

        // 1. Total salary per department

        Map<String, Double> totalSalaryByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment,
                                Collectors.summingDouble(
                                        AnalyticsEmployee::getSalary
                                )
                        ));

        System.out.println("\nTotal salary per department:");
        totalSalaryByDepartment.forEach((department, total) ->
                System.out.println(department + " = " + total)
        );

        // 2. Average salary per department

        Map<String, Double> averageSalaryByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment,
                                Collectors.averagingDouble(
                                        AnalyticsEmployee::getSalary
                                )
                        ));

        System.out.println("\nAverage salary per department:");
        averageSalaryByDepartment.forEach((department, average) ->
                System.out.println(department + " = " + average)
        );

        // 3. Total salary of all employees

        double totalSalary =
                employees.stream()
                        .collect(Collectors.summingDouble(
                                AnalyticsEmployee::getSalary
                        ));

        System.out.println("\nTotal salary of all employees: "
                + totalSalary);

        // 4. Average salary of all employees

        double averageSalary =
                employees.stream()
                        .collect(Collectors.averagingDouble(
                                AnalyticsEmployee::getSalary
                        ));

        System.out.println("Average salary of all employees: "
                + averageSalary);


        // =========================================
        // PART D - SUMMARY STATISTICS (15 MARKS)
        // =========================================

        System.out.println("\n========== PART D: SUMMARY STATISTICS ==========");

        // 1. Statistics for all employees

        DoubleSummaryStatistics salaryStatistics =
                employees.stream()
                        .collect(Collectors.summarizingDouble(
                                AnalyticsEmployee::getSalary
                        ));

        System.out.println("\nOverall Salary Statistics:");

        System.out.println("Count: " + salaryStatistics.getCount());
        System.out.println("Sum: " + salaryStatistics.getSum());
        System.out.println("Minimum: " + salaryStatistics.getMin());
        System.out.println("Maximum: " + salaryStatistics.getMax());
        System.out.println("Average: " + salaryStatistics.getAverage());

        // 2. Statistics per department

        Map<String, DoubleSummaryStatistics> departmentStatistics =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment,
                                Collectors.summarizingDouble(
                                        AnalyticsEmployee::getSalary
                                )
                        ));

        System.out.println("\nDepartment-wise Salary Statistics:");

        departmentStatistics.forEach((department, stats) -> {

            System.out.println("\nDepartment: " + department);
            System.out.println("Count: " + stats.getCount());
            System.out.println("Sum: " + stats.getSum());
            System.out.println("Minimum: " + stats.getMin());
            System.out.println("Maximum: " + stats.getMax());
            System.out.println("Average: " + stats.getAverage());

        });


        // =========================================
        // PART E - MAXIMUM AND MINIMUM (15 MARKS)
        // =========================================

        System.out.println("\n========== PART E: MAXIMUM AND MINIMUM ==========");

        Comparator<AnalyticsEmployee> salaryComparator =
                Comparator.comparingDouble(
                        AnalyticsEmployee::getSalary
                );

        // 1. Highest-paid employee

        Optional<AnalyticsEmployee> highestPaid =
                employees.stream()
                        .collect(Collectors.maxBy(salaryComparator));

        System.out.println("\nHighest-paid employee:");
        highestPaid.ifPresent(System.out::println);

        // 2. Lowest-paid employee

        Optional<AnalyticsEmployee> lowestPaid =
                employees.stream()
                        .collect(Collectors.minBy(salaryComparator));

        System.out.println("\nLowest-paid employee:");
        lowestPaid.ifPresent(System.out::println);

        // 3. Highest-paid employee per department

        Map<String, Optional<AnalyticsEmployee>> highestByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment,
                                Collectors.maxBy(salaryComparator)
                        ));

        System.out.println("\nHighest-paid employee per department:");

        highestByDepartment.forEach((department, employee) ->
                System.out.println(department + " = "
                        + employee.orElse(null))
        );

        // 4. Lowest-paid employee per department

        Map<String, Optional<AnalyticsEmployee>> lowestByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment,
                                Collectors.minBy(salaryComparator)
                        ));

        System.out.println("\nLowest-paid employee per department:");

        lowestByDepartment.forEach((department, employee) ->
                System.out.println(department + " = "
                        + employee.orElse(null))
        );


        // =========================================
        // PART F - DOWNSTREAM COLLECTORS (20 MARKS)
        // =========================================

        System.out.println("\n========== PART F: DOWNSTREAM COLLECTORS ==========");

        // 1. Group employees by department and collect names

        Map<String, List<String>> employeeNames =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment,
                                Collectors.mapping(
                                        AnalyticsEmployee::getName,
                                        Collectors.toList()
                                )
                        ));

        System.out.println("\nDepartment-wise employee names:");

        employeeNames.forEach((department, names) ->
                System.out.println(department + " = " + names)
        );

        // 2. Average age per department

        Map<String, Double> averageAgeByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment,
                                Collectors.averagingInt(
                                        AnalyticsEmployee::getAge
                                )
                        ));

        System.out.println("\nAverage age per department:");

        averageAgeByDepartment.forEach((department, averageAge) ->
                System.out.println(department + " = " + averageAge)
        );

        // 3. Count employees earning above 45000 per department

        Map<String, Long> highSalaryByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment,
                                Collectors.filtering(
                                        e -> e.getSalary() > 45000,
                                        Collectors.counting()
                                )
                        ));

        System.out.println("\nEmployees earning above 45000 per department:");

        highSalaryByDepartment.forEach((department, count) ->
                System.out.println(department + " = " + count)
        );

        // 4. Total salary using downstream collector

        Map<String, Double> departmentTotalSalary =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment,
                                Collectors.summingDouble(
                                        AnalyticsEmployee::getSalary
                                )
                        ));

        System.out.println("\nDepartment-wise total salary:");

        departmentTotalSalary.forEach((department, total) ->
                System.out.println(department + " = " + total)
        );


        // =========================================
        // BONUS - DEPARTMENT-WISE SALARY REPORT
        // =========================================

        System.out.println("\n========== BONUS: SALARY REPORT ==========");

        Map<String, String> salaryReport =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                AnalyticsEmployee::getDepartment,
                                Collectors.collectingAndThen(
                                        Collectors.summarizingDouble(
                                                AnalyticsEmployee::getSalary
                                        ),
                                        stats -> "Count: " + stats.getCount()
                                                + ", Total: " + stats.getSum()
                                                + ", Average: " + stats.getAverage()
                                                + ", Highest: " + stats.getMax()
                                                + ", Lowest: " + stats.getMin()
                                )
                        ));

        salaryReport.forEach((department, report) -> {
            System.out.println("\nDepartment: " + department);
            System.out.println(report);
        });

        System.out.println("\n========== DAY 70 COMPLETED ==========");

    }
}
