
import java.util.*;
import java.util.stream.Collectors;

class TechEmployee {

    private int id;
    private String name;
    private String department;
    private double salary;
    private int age;

    // Constructor
    public TechEmployee(int id, String name,
                        String department, double salary, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    // Getters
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

    // toString()
    @Override
    public String toString() {
        return id + " | " + name + " | " +
                department + " | " + salary + " | " + age;
    }
}

public class Day69 {

    public static void main(String[] args) {

        // =====================================
        // PART A: EMPLOYEE DATA
        // =====================================

        ArrayList<TechEmployee> employees = new ArrayList<>();

        employees.add(new TechEmployee(101, "Rahul", "IT", 45000, 25));
        employees.add(new TechEmployee(102, "Priya", "HR", 52000, 28));
        employees.add(new TechEmployee(103, "Amit", "IT", 38000, 24));
        employees.add(new TechEmployee(104, "Sneha", "Finance", 60000, 30));
        employees.add(new TechEmployee(105, "Karan", "IT", 55000, 29));
        employees.add(new TechEmployee(106, "Neha", "HR", 42000, 26));
        employees.add(new TechEmployee(107, "Arjun", "Finance", 70000, 32));
        employees.add(new TechEmployee(108, "Pooja", "IT", 30000, 23));
        employees.add(new TechEmployee(109, "Vikram", "Finance", 65000, 31));
        employees.add(new TechEmployee(110, "Meera", "HR", 48000, 27));
        employees.add(new TechEmployee(111, "Rohan", "IT", 50000, 28));
        employees.add(new TechEmployee(112, "Anjali", "Finance", 58000, 29));

        System.out.println("========== PART A ==========");
        employees.forEach(System.out::println);


        // =====================================
        // PART B: COLLECTORS.toList()
        // =====================================

        System.out.println("\n========== PART B ==========");

        // 1. IT employees
        List<TechEmployee> itEmployees = employees.stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .collect(Collectors.toList());

        System.out.println("\nIT Employees:");
        itEmployees.forEach(System.out::println);


        // 2. Salary greater than 50000
        List<TechEmployee> highSalaryEmployees = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .collect(Collectors.toList());

        System.out.println("\nSalary Greater Than 50000:");
        highSalaryEmployees.forEach(System.out::println);


        // 3. Employees older than 27
        List<TechEmployee> olderEmployees = employees.stream()
                .filter(e -> e.getAge() > 27)
                .collect(Collectors.toList());

        System.out.println("\nEmployees Older Than 27:");
        olderEmployees.forEach(System.out::println);


        // 4. Employee names beginning with A
        List<String> namesStartingWithA = employees.stream()
                .map(TechEmployee::getName)
                .filter(name -> name.startsWith("A"))
                .collect(Collectors.toList());

        System.out.println("\nNames Starting With A:");
        System.out.println(namesStartingWithA);


        // 5. Top five highest-paid employees
        List<TechEmployee> topFiveEmployees = employees.stream()
                .sorted(Comparator.comparingDouble(
                        TechEmployee::getSalary).reversed())
                .limit(5)
                .collect(Collectors.toList());

        System.out.println("\nTop Five Highest-Paid Employees:");
        topFiveEmployees.forEach(System.out::println);


        // =====================================
        // PART C: COLLECTORS.toSet()
        // =====================================

        System.out.println("\n========== PART C ==========");

        // 1. Unique departments
        Set<String> departments = employees.stream()
                .map(TechEmployee::getDepartment)
                .collect(Collectors.toSet());

        System.out.println("\nUnique Departments:");
        System.out.println(departments);


        // 2. Unique employee names
        Set<String> employeeNames = employees.stream()
                .map(TechEmployee::getName)
                .collect(Collectors.toSet());

        System.out.println("\nUnique Employee Names:");
        System.out.println(employeeNames);


        // 3. Count unique departments
        System.out.println("\nUnique Department Count:");
        System.out.println(departments.size());


        // 4. LinkedHashSet
        Set<String> linkedDepartments = employees.stream()
                .map(TechEmployee::getDepartment)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        System.out.println("\nLinkedHashSet Departments:");
        System.out.println(linkedDepartments);


        // 5. TreeSet
        Set<String> sortedDepartments = employees.stream()
                .map(TechEmployee::getDepartment)
                .collect(Collectors.toCollection(TreeSet::new));

        System.out.println("\nTreeSet Departments:");
        System.out.println(sortedDepartments);


        // =====================================
        // PART D: COLLECTORS.toMap()
        // =====================================

        System.out.println("\n========== PART D ==========");

        // 1. ID -> Employee Name
        Map<Integer, String> employeeMap = employees.stream()
                .collect(Collectors.toMap(
                        TechEmployee::getId,
                        TechEmployee::getName
                ));

        System.out.println("\nID -> Name:");
        employeeMap.forEach((id, name) ->
                System.out.println(id + " = " + name));


        // 2. ID -> Complete Employee Object
        Map<Integer, TechEmployee> employeeObjectMap = employees.stream()
                .collect(Collectors.toMap(
                        TechEmployee::getId,
                        employee -> employee
                ));

        System.out.println("\nID -> Employee Object:");
        employeeObjectMap.forEach((id, employee) ->
                System.out.println(id + " = " + employee));


        // 3. Name -> Salary
        Map<String, Double> salaryMap = employees.stream()
                .collect(Collectors.toMap(
                        TechEmployee::getName,
                        TechEmployee::getSalary
                ));

        System.out.println("\nName -> Salary:");
        salaryMap.forEach((name, salary) ->
                System.out.println(name + " = " + salary));


        // 4. Print Map entries
        System.out.println("\nEmployee Map Entries:");
        employeeMap.forEach((key, value) ->
                System.out.println("Key: " + key + ", Value: " + value));


        // 5. Duplicate key handling

        List<TechEmployee> employeesWithDuplicate = new ArrayList<>(employees);

        employeesWithDuplicate.add(
                new TechEmployee(101, "Rahul Sharma", "IT", 60000, 26)
        );

        // Keep existing value
        Map<Integer, String> keepExisting = employeesWithDuplicate.stream()
                .collect(Collectors.toMap(
                        TechEmployee::getId,
                        TechEmployee::getName,
                        (oldValue, newValue) -> oldValue
                ));

        System.out.println("\nKeep Existing Value:");
        System.out.println(keepExisting.get(101));


        // Keep replacement value
        Map<Integer, String> keepReplacement = employeesWithDuplicate.stream()
                .collect(Collectors.toMap(
                        TechEmployee::getId,
                        TechEmployee::getName,
                        (oldValue, newValue) -> newValue
                ));

        System.out.println("\nKeep Replacement Value:");
        System.out.println(keepReplacement.get(101));


        // =====================================
        // PART E: COLLECTORS.joining()
        // =====================================

        System.out.println("\n========== PART E ==========");

        // 1. Join all employee names
        String allNames = employees.stream()
                .map(TechEmployee::getName)
                .collect(Collectors.joining(", "));

        System.out.println("\nAll Employee Names:");
        System.out.println(allNames);


        // 2. Join IT employee names
        String itNames = employees.stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .map(TechEmployee::getName)
                .collect(Collectors.joining(" | "));

        System.out.println("\nIT Employee Names:");
        System.out.println(itNames);


        // 3. Join with prefix and suffix
        String formattedNames = employees.stream()
                .map(TechEmployee::getName)
                .collect(Collectors.joining(", ", "[", "]"));

        System.out.println("\nFormatted Employee Names:");
        System.out.println(formattedNames);


        // 4. Join unique department names
        String uniqueDepartmentNames = employees.stream()
                .map(TechEmployee::getDepartment)
                .distinct()
                .collect(Collectors.joining(", "));

        System.out.println("\nUnique Departments Joined:");
        System.out.println(uniqueDepartmentNames);


        // 5. Employee report
        String employeeReport = employees.stream()
                .map(TechEmployee::getName)
                .collect(Collectors.joining(", ", "EMPLOYEES: ", ""));

        System.out.println("\nEmployee Report:");
        System.out.println(employeeReport);


        // =====================================
        // BONUS CHALLENGE
        // =====================================

        System.out.println("\n========== BONUS ==========");

        String bonusResult = employees.stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .filter(e -> e.getSalary() > 40000)
                .sorted(Comparator.comparingDouble(
                        TechEmployee::getSalary).reversed())
                .map(TechEmployee::getName)
                .collect(Collectors.joining(" -> "));

        System.out.println(bonusResult);

    }
}


/*
=========================================
PART F: CONCEPTUAL QUESTIONS AND ANSWERS
=========================================

1. Difference between map() and collect():

   map() transforms each Stream element into another value.

   collect() gathers processed Stream elements into a
   final result such as List, Set, Map or String.

2. Difference between toList() and toSet():

   toList() collects elements into a List.
   It allows duplicate elements and preserves encounter order
   for an ordered Stream.

   toSet() collects elements into a Set.
   It removes duplicates but does not guarantee iteration order.

3. Why does toMap() throw an exception for duplicate keys?

   A Map cannot contain duplicate keys.

   If two employees produce the same key, the two-argument
   toMap() cannot decide which value should be retained.

   Therefore, it throws IllegalStateException.

4. Purpose of the merge function:

   The merge function decides what happens when duplicate
   keys are encountered.

   (a, b) -> a : Keep existing value.
   (a, b) -> b : Keep replacement value.
   (a, b) -> a + ", " + b : Combine values.

5. Difference between HashSet, LinkedHashSet and TreeSet:

   HashSet:
   Does not guarantee insertion or sorted order.

   LinkedHashSet:
   Maintains insertion order.

   TreeSet:
   Maintains elements in sorted order.

6. Why use Collectors.joining()?

   It combines multiple Strings into one String.

   Real-world applications include:
   Generating reports, CSV data, formatted output,
   and comma-separated employee names.

=========================================
*/
