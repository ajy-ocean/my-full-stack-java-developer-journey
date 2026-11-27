import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import java.util.stream.Collectors;

class MncEmployee {

    private int employeeId;
    private String employeeName;
    private String department;
    private double salary;
    private int age;

    // Parameterized constructor
    public MncEmployee(int employeeId, String employeeName,
                    String department, double salary, int age) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    // Getters and Setters
    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Display employee details
    public void displayEmployee() {
        System.out.println(this);
    }

    // Override toString()
    @Override
    public String toString() {
        return "Employee {" +
                "ID=" + employeeId +
                ", Name='" + employeeName + '\'' +
                ", Department='" + department + '\'' +
                ", Salary=" + salary +
                ", Age=" + age +
                '}';
    }
}


public class Day67 {

    public static void main(String[] args) {

        // =====================================
        // PART B - CREATE EMPLOYEE RECORDS
        // =====================================

        ArrayList<MncEmployee> employees = new ArrayList<>();

        employees.add(new MncEmployee(101, "Rahul", "IT", 45000, 25));
        employees.add(new MncEmployee(102, "Priya", "HR", 52000, 28));
        employees.add(new MncEmployee(103, "Amit", "IT", 38000, 24));
        employees.add(new MncEmployee(104, "Sneha", "Finance", 60000, 30));
        employees.add(new MncEmployee(105, "Karan", "IT", 55000, 29));
        employees.add(new MncEmployee(106, "Neha", "HR", 42000, 26));
        employees.add(new MncEmployee(107, "Arjun", "Finance", 70000, 32));
        employees.add(new MncEmployee(108, "Pooja", "IT", 30000, 23));

        System.out.println("========== ALL EMPLOYEES ==========");

        employees.forEach(System.out::println);


        // =====================================
        // PART C - FILTER OPERATIONS
        // =====================================

        System.out.println("\n========== PART C: FILTER OPERATIONS ==========");

        // 1. Salary greater than 40000
        System.out.println("\n1. Employees with salary greater than 40000:");

        employees.stream()
                .filter(e -> e.getSalary() > 40000)
                .forEach(System.out::println);


        // 2. Employees belonging to IT department
        System.out.println("\n2. IT Department Employees:");

        employees.stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .forEach(System.out::println);


        // 3. Employees whose age is greater than 25
        System.out.println("\n3. Employees older than 25:");

        employees.stream()
                .filter(e -> e.getAge() > 25)
                .forEach(System.out::println);


        // 4. Salary between 40000 and 60000 inclusive
        System.out.println("\n4. Salary between 40000 and 60000:");

        employees.stream()
                .filter(e -> e.getSalary() >= 40000 &&
                        e.getSalary() <= 60000)
                .forEach(System.out::println);


        // 5. Names starting with A
        System.out.println("\n5. Employees whose names start with A:");

        employees.stream()
                .filter(e -> e.getEmployeeName().startsWith("A"))
                .forEach(System.out::println);


        // =====================================
        // PART D - MAP OPERATIONS
        // =====================================

        System.out.println("\n========== PART D: MAP OPERATIONS ==========");

        // 1. Display only employee names
        System.out.println("\n1. Employee Names:");

        employees.stream()
                .map(MncEmployee::getEmployeeName)
                .forEach(System.out::println);


        // 2. Display only employee salaries
        System.out.println("\n2. Employee Salaries:");

        employees.stream()
                .map(MncEmployee::getSalary)
                .forEach(System.out::println);


        // 3. Convert names into uppercase
        System.out.println("\n3. Employee Names in Uppercase:");

        employees.stream()
                .map(e -> e.getEmployeeName().toUpperCase())
                .forEach(System.out::println);


        // 4. Employee names with 10% salary increase
        System.out.println("\n4. Salary Increased by 10%:");

        employees.stream()
                .map(e -> e.getEmployeeName() +
                        " - Updated Salary: " +
                        (e.getSalary() * 1.10))
                .forEach(System.out::println);


        // 5. Display length of employee names
        System.out.println("\n5. Employee Name Length:");

        employees.stream()
                .map(e -> e.getEmployeeName().length())
                .forEach(System.out::println);


        // =====================================
        // PART E - FILTER AND MAP COMBINED
        // =====================================

        System.out.println("\n========== PART E: FILTER + MAP ==========");

        // 1. IT employees and their names
        System.out.println("\n1. IT Employee Names:");

        employees.stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .map(MncEmployee::getEmployeeName)
                .forEach(System.out::println);


        // 2. Salary greater than 45000 and uppercase names
        System.out.println("\n2. Names in Uppercase with Salary > 45000:");

        employees.stream()
                .filter(e -> e.getSalary() > 45000)
                .map(e -> e.getEmployeeName().toUpperCase())
                .forEach(System.out::println);


        // 3. Employees older than 25 and their salaries
        System.out.println("\n3. Salaries of Employees Older Than 25:");

        employees.stream()
                .filter(e -> e.getAge() > 25)
                .map(MncEmployee::getSalary)
                .forEach(System.out::println);


        // 4. HR employees and names with 15% salary increase
        System.out.println("\n4. HR Employees with 15% Salary Increase:");

        employees.stream()
                .filter(e -> e.getDepartment().equals("HR"))
                .map(e -> e.getEmployeeName() +
                        " - Updated Salary: " +
                        (e.getSalary() * 1.15))
                .forEach(System.out::println);


        // =====================================
        // PART F - STREAM CREATION AND TERMINAL OPERATIONS
        // =====================================

        System.out.println("\n========== PART F: STREAM OPERATIONS ==========");

        // 1. Stream.of()
        System.out.println("\n1. Stream.of():");

        Stream.of("Java", "Spring Boot", "Hibernate")
                .forEach(System.out::println);


        // 2. Arrays.stream()
        System.out.println("\n2. Arrays.stream():");

        int[] numbers = {10, 20, 30, 40, 50};

        Arrays.stream(numbers)
                .forEach(System.out::println);


        // 3. Count IT department employees
        System.out.println("\n3. IT Employee Count:");

        long itCount = employees.stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .count();

        System.out.println("Total IT Employees: " + itCount);


        // 4. Stream.empty()
        System.out.println("\n4. Empty Stream Count:");

        Stream<String> emptyStream = Stream.empty();

        System.out.println("Empty Stream Count: " +
                emptyStream.count());


        // 5. Demonstrate Stream cannot be reused
        System.out.println("\n5. Stream Reusability:");

        Stream<Integer> stream = Stream.of(10, 20, 30);

        System.out.println("First terminal operation:");

        stream.forEach(System.out::println);

        System.out.println("Second terminal operation:");

        try {
            stream.forEach(System.out::println);
        } catch (IllegalStateException e) {
            System.out.println(
                    "Exception: " + e.getClass().getSimpleName()
            );
            System.out.println(
                    "A Stream cannot be reused after a terminal operation."
            );
        }


        // =====================================
        // PART G - CONCEPTUAL QUESTIONS
        // =====================================

        System.out.println("\n========== PART G: CONCEPTUAL ANSWERS ==========");

        System.out.println("\n1. Difference between filter() and map():");
        System.out.println(
                "filter() selects elements based on a condition, " +
                        "whereas map() transforms each element into another value."
        );

        System.out.println("\n2. Why is Stream called a processing pipeline?");
        System.out.println(
                "Because data passes through a sequence of operations " +
                        "such as filter(), map() and forEach() to produce a result."
        );

        System.out.println("\n3. Why can't we reuse a Stream?");
        System.out.println(
                "Because a terminal operation consumes the Stream. " +
                        "After consumption, it cannot be operated on again."
        );

        System.out.println("\n4. What is lazy evaluation?");
        System.out.println(
                "Intermediate operations do not execute immediately. " +
                        "They execute when a terminal operation is invoked."
        );

        System.out.println("\n5. Does Stream API modify the original Collection?");
        System.out.println(
                "No. Stream operations generally process the data " +
                        "without modifying the original Collection."
        );


        // =====================================
        // BONUS - FILTER + MAP + COLLECT
        // =====================================

        System.out.println("\n========== BONUS: SALARY INCREASE BY 5% ==========");

        List<Double> updatedSalaries = employees.stream()
                .filter(e -> e.getSalary() > 40000)
                .map(e -> e.getSalary() * 1.05)
                .collect(Collectors.toList());

        System.out.println("Updated Salaries:");

        System.out.println(updatedSalaries);


        // =====================================
        // END OF PROGRAM
        // =====================================

        System.out.println("\n========== DAY 67 ASSIGNMENT COMPLETED ==========");

    }
}
