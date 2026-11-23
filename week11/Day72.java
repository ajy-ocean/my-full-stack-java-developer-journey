
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

class Day72Employee {

    private int id;
    private String name;
    private String department;
    private double salary;
    private boolean active;

    // Parameterized constructor
    public Day72Employee(int id, String name, String department,
                         double salary, boolean active) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.active = active;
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

    public boolean isActive() {
        return active;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Department: " + department +
                ", Salary: " + salary +
                ", Active: " + active;
    }
}


// Employee Service Class
class Day72EmployeeService {

    private List<Day72Employee> employees = new ArrayList<>();

    // Initialize employee records
    public Day72EmployeeService() {

        employees.add(new Day72Employee(101, "Rahul", "IT", 50000, true));
        employees.add(new Day72Employee(102, "Priya", "HR", 45000, true));
        employees.add(new Day72Employee(103, "Amit", "Finance", 60000, false));
        employees.add(new Day72Employee(104, "Neha", "IT", 55000, true));
        employees.add(new Day72Employee(105, "Karan", "Sales", 40000, true));
        employees.add(new Day72Employee(106, "Sneha", "Finance", 75000, true));
        employees.add(new Day72Employee(107, "Arjun", "IT", 35000, false));
    }


    // TASK A: Find employee using Optional
    public Optional<Day72Employee> findEmployeeById(int id) {

        for (Day72Employee employee : employees) {

            if (employee.getId() == id) {
                return Optional.of(employee);
            }
        }

        return Optional.empty();
    }


    // TASK B: Demonstrate filter()
    public Optional<Day72Employee> findHighSalaryEmployee(int id) {

        return findEmployeeById(id)
                .filter(emp -> emp.getSalary() > 50000);
    }


    // TASK C: Demonstrate map()
    public Optional<String> getEmployeeNameInUppercase(int id) {

        return findEmployeeById(id)
                .map(Day72Employee::getName)
                .map(String::toUpperCase);
    }


    // TASK D: Demonstrate flatMap()

    public Optional<String> getDepartment(Day72Employee employee) {

        return Optional.ofNullable(employee.getDepartment());
    }

    public Optional<String> getEmployeeDepartment(int id) {

        return findEmployeeById(id)
                .flatMap(this::getDepartment);
    }


    // TASK E: Multiple filter() operations
    public Optional<Day72Employee> findActiveHighSalaryITEmployee(int id) {

        return findEmployeeById(id)
                .filter(Day72Employee::isActive)
                .filter(emp -> emp.getDepartment().equals("IT"))
                .filter(emp -> emp.getSalary() > 40000);
    }


    // TASK F: Demonstrate or()
    public Optional<Day72Employee> findEmployeeWithFallback(int id) {

        return findEmployeeById(id)
                .or(() -> Optional.of(
                        new Day72Employee(
                                0,
                                "Guest Employee",
                                "General",
                                0.0,
                                true
                        )
                ));
    }


    // TASK G: Optional.stream()
    public void printEmployeeUsingStream(int id) {

        findEmployeeById(id)
                .stream()
                .forEach(System.out::println);
    }


    // TASK H: Optional chaining
    public String getEmployeeDisplayName(int id) {

        return findEmployeeById(id)
                .map(Day72Employee::getName)
                .filter(name -> name.length() >= 4)
                .map(String::toUpperCase)
                .orElse("UNKNOWN");
    }


    // BONUS: Find employees using List, Stream and Optional
    public List<Day72Employee> findEmployeesByIds(List<Integer> ids) {

        return ids.stream()
                .map(this::findEmployeeById)
                .flatMap(Optional::stream)
                .collect(Collectors.toList());
    }
}


// Main Class
public class Day72 {

    public static void main(String[] args) {

        Day72EmployeeService service = new Day72EmployeeService();


        // TASK A
        System.out.println("\n========== TASK A: FIND EMPLOYEE ==========");

        System.out.println("ID 101: " +
                service.findEmployeeById(101));

        System.out.println("ID 999: " +
                service.findEmployeeById(999));


        // TASK B
        System.out.println("\n========== TASK B: FILTER ==========");

        System.out.println("ID 101: " +
                service.findHighSalaryEmployee(101));

        System.out.println("ID 104: " +
                service.findHighSalaryEmployee(104));

        System.out.println("ID 999: " +
                service.findHighSalaryEmployee(999));


        // TASK C
        System.out.println("\n========== TASK C: MAP ==========");

        System.out.println("ID 101: " +
                service.getEmployeeNameInUppercase(101));

        System.out.println("ID 999: " +
                service.getEmployeeNameInUppercase(999));


        // TASK D
        System.out.println("\n========== TASK D: FLATMAP ==========");

        System.out.println("ID 101: " +
                service.getEmployeeDepartment(101));

        System.out.println("ID 999: " +
                service.getEmployeeDepartment(999));


        // TASK E
        System.out.println("\n========== TASK E: MULTIPLE FILTERS ==========");

        System.out.println("ID 101: " +
                service.findActiveHighSalaryITEmployee(101));

        System.out.println("ID 104: " +
                service.findActiveHighSalaryITEmployee(104));

        System.out.println("ID 107: " +
                service.findActiveHighSalaryITEmployee(107));

        System.out.println("ID 102: " +
                service.findActiveHighSalaryITEmployee(102));

        System.out.println("ID 999: " +
                service.findActiveHighSalaryITEmployee(999));


        // TASK F
        System.out.println("\n========== TASK F: OR ==========");

        System.out.println("ID 101: " +
                service.findEmployeeWithFallback(101));

        System.out.println("ID 999: " +
                service.findEmployeeWithFallback(999));


        // TASK G
        System.out.println("\n========== TASK G: OPTIONAL STREAM ==========");

        System.out.println("Employee with ID 101:");

        service.printEmployeeUsingStream(101);

        System.out.println("Employee with ID 999:");

        service.printEmployeeUsingStream(999);

        System.out.println("Stream processing completed.");


        // TASK H
        System.out.println("\n========== TASK H: OPTIONAL CHAINING ==========");

        System.out.println("ID 101: " +
                service.getEmployeeDisplayName(101));

        System.out.println("ID 102: " +
                service.getEmployeeDisplayName(102));

        System.out.println("ID 999: " +
                service.getEmployeeDisplayName(999));


        // BONUS
        System.out.println("\n========== BONUS: STREAM + FLATMAP ==========");

        List<Integer> ids = Arrays.asList(
                101, 999, 103, 888, 106
        );

        List<Day72Employee> result =
                service.findEmployeesByIds(ids);

        result.forEach(System.out::println);


        System.out.println("\n========== DAY 72 COMPLETED ==========");
    }
}
