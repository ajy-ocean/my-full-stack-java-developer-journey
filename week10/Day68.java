import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;

class FangEmployee {

    private int id;
    private String name;
    private String department;
    private double salary;
    private int age;

    public FangEmployee(int id, String name, String department,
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

    // Equality is based on employee ID
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof FangEmployee)) {
            return false;
        }

        FangEmployee other = (FangEmployee) obj;

        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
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

public class Day68 {

    public static void main(String[] args) {

        // PART A - Employee Records

        ArrayList<FangEmployee> employees = new ArrayList<>();

        employees.add(new FangEmployee(101, "Rahul", "IT", 45000, 25));
        employees.add(new FangEmployee(102, "Priya", "HR", 52000, 28));
        employees.add(new FangEmployee(103, "Amit", "IT", 38000, 24));
        employees.add(new FangEmployee(104, "Sneha", "Finance", 60000, 30));
        employees.add(new FangEmployee(105, "Karan", "IT", 55000, 29));
        employees.add(new FangEmployee(106, "Neha", "HR", 42000, 26));
        employees.add(new FangEmployee(107, "Arjun", "Finance", 70000, 32));
        employees.add(new FangEmployee(108, "Pooja", "IT", 30000, 23));
        employees.add(new FangEmployee(109, "Rahul", "IT", 45000, 25));
        employees.add(new FangEmployee(110, "Vikram", "Finance", 65000, 31));

        System.out.println("===== PART A: ALL EMPLOYEES =====");

        employees.forEach(System.out::println);


        // PART B - sorted() Operations

        System.out.println("\n===== PART B: SORTING =====");

        System.out.println("\n1. Salary Ascending:");

        employees.stream()
                .sorted(Comparator.comparingDouble(
                        FangEmployee::getSalary))
                .forEach(System.out::println);


        System.out.println("\n2. Salary Descending:");

        employees.stream()
                .sorted(Comparator.comparingDouble(
                        FangEmployee::getSalary).reversed())
                .forEach(System.out::println);


        System.out.println("\n3. Alphabetical Order:");

        employees.stream()
                .sorted(Comparator.comparing(
                        FangEmployee::getName))
                .forEach(System.out::println);


        System.out.println("\n4. Age Ascending:");

        employees.stream()
                .sorted(Comparator.comparingInt(
                        FangEmployee::getAge))
                .forEach(System.out::println);


        System.out.println("\n5. Top 3 Highest Paid Employees:");

        employees.stream()
                .sorted(Comparator.comparingDouble(
                        FangEmployee::getSalary).reversed())
                .limit(3)
                .forEach(System.out::println);


        // PART C - distinct() Operation

        System.out.println("\n===== PART C: DISTINCT =====");

        System.out.println("\nEmployees after distinct():");

        employees.stream()
                .distinct()
                .forEach(System.out::println);

        System.out.println("\nTotal employees after distinct():");

        long distinctCount = employees.stream()
                .distinct()
                .count();

        System.out.println(distinctCount);


        // PART D - limit() and skip()

        System.out.println("\n===== PART D: LIMIT AND SKIP =====");

        System.out.println("\n1. First 3 Employees:");

        employees.stream()
                .limit(3)
                .forEach(System.out::println);


        System.out.println("\n2. First 5 Employees:");

        employees.stream()
                .limit(5)
                .forEach(System.out::println);


        System.out.println("\n3. Skip First 3 Employees:");

        employees.stream()
                .skip(3)
                .forEach(System.out::println);


        System.out.println("\n4. Employees at Positions 4 to 6:");

        employees.stream()
                .skip(3)
                .limit(3)
                .forEach(System.out::println);


        System.out.println("\n5. Pagination:");

        int pageNumber = 2;
        int pageSize = 3;

        int skipCount = (pageNumber - 1) * pageSize;

        employees.stream()
                .skip(skipCount)
                .limit(pageSize)
                .forEach(System.out::println);


        // PART E - peek() Operation

        System.out.println("\n===== PART E: PEEK =====");

        employees.stream()

                .filter(e -> e.getSalary() > 40000)

                .peek(e -> System.out.println(
                        "After filtering: " + e))

                .map(FangEmployee::getName)

                .peek(name -> System.out.println(
                        "After mapping: " + name))

                .forEach(name -> System.out.println(
                        "Final result: " + name));


        // PART F - count(), min() and max()

        System.out.println("\n===== PART F: AGGREGATE OPERATIONS =====");


        // 1. Total Employee Count

        long totalCount = employees.stream()
                .count();

        System.out.println("\nTotal Employees: " + totalCount);


        // 2. IT Employee Count

        long itCount = employees.stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .count();

        System.out.println("IT Employees: " + itCount);


        // 3. Highest Salary

        System.out.println("\nHighest Paid Employee:");

        employees.stream()
                .max(Comparator.comparingDouble(
                        FangEmployee::getSalary))
                .ifPresent(System.out::println);


        // 4. Lowest Salary

        System.out.println("\nLowest Paid Employee:");

        employees.stream()
                .min(Comparator.comparingDouble(
                        FangEmployee::getSalary))
                .ifPresent(System.out::println);


        // 5. Oldest Employee

        System.out.println("\nOldest Employee:");

        employees.stream()
                .max(Comparator.comparingInt(
                        FangEmployee::getAge))
                .ifPresent(System.out::println);


        // 6. Youngest Employee

        System.out.println("\nYoungest Employee:");

        employees.stream()
                .min(Comparator.comparingInt(
                        FangEmployee::getAge))
                .ifPresent(System.out::println);


        // Empty Stream and Optional

        System.out.println("\nMinimum from Empty Stream:");

        Optional<FangEmployee> emptyResult =
                employees.stream()
                        .filter(e -> e.getSalary() < 0)
                        .min(Comparator.comparingDouble(
                                FangEmployee::getSalary));

        FangEmployee result = emptyResult.orElse(null);

        if (result == null) {
            System.out.println("No employee found!");
        } else {
            System.out.println(result);
        }


        // BONUS - Combined Stream Pipeline

        System.out.println("\n===== BONUS QUESTION =====");

        employees.stream()

                .filter(e -> e.getDepartment().equals("IT"))

                .sorted(Comparator.comparingDouble(
                        FangEmployee::getSalary).reversed())

                .skip(1)

                .limit(2)

                .map(FangEmployee::getName)

                .forEach(System.out::println);

    }
}

/*
1. Q: What is the difference between sorted() and distinct()?

Answer: sorted() arranges elements in a specific order, while distinct() removes duplicate elements from a Stream.

2. Q: Why do custom objects need equals() and hashCode() for distinct()?

Answer: Custom objects need equals() and hashCode() to identify duplicate objects based on their content rather than their memory references.

3. Q: What is the difference between limit() and skip()?

Answer: limit() selects the first specified number of elements, while skip() ignores the specified number of elements and processes the remaining ones.

4. Q: Why does min() return Optional<T> instead of directly returning an object?

Answer: Because a Stream might be empty. Optional<T> safely handles the possibility that no minimum element exists and prevents NullPointerException.

5. Q: Why should peek() generally be used for debugging rather than modifying employee data?

Answer: peek() is mainly used to inspect elements during Stream processing. Modifying data inside peek() can cause unexpected side effects and make code difficult to understand and maintain.
 */
