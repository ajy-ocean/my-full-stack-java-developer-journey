
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Supplier;

class TestEmployee {

    private int id;
    private String name;
    private String department;
    private double salary;

    // Parameterized Constructor
    public TestEmployee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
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

    // toString()
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}

// ===============================
// Custom Exception
// ===============================
class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(String message) {
        super(message);
    }
}

// ===============================
// EmployeeService Class
// ===============================
class EmployeeService {

    private ArrayList<TestEmployee> employees = new ArrayList<>();

    // Constructor: Add employee records
    public EmployeeService() {

        employees.add(new TestEmployee(101, "Rahul", "IT", 50000));
        employees.add(new TestEmployee(102, "Priya", "HR", 45000));
        employees.add(new TestEmployee(103, "Amit", "Finance", 60000));
        employees.add(new TestEmployee(104, "Neha", "IT", 55000));
        employees.add(new TestEmployee(105, "Karan", "Sales", 40000));
    }

    // Task A: Search employee using Optional
    public Optional<TestEmployee> findEmployeeById(int id) {

        for (TestEmployee employee : employees) {

            if (employee.getId() == id) {
                return Optional.of(employee);
            }
        }

        return Optional.empty();
    }

    // Task B: Demonstrate ofNullable()
    public Optional<String> getEmployeeName(TestEmployee employee) {

        if (employee == null) {
            return Optional.ofNullable(null);
        }

        return Optional.ofNullable(employee.getName());
    }

    // Task E: Demonstrate orElse()
    public TestEmployee getEmployeeOrDefault(int id) {

        return findEmployeeById(id).orElse(
                new TestEmployee(0, "Default Employee", "Not Assigned", 0.0)
        );
    }

    // Task F: Demonstrate orElseGet()
    public TestEmployee getEmployeeOrDefaultLazy(int id) {

        Supplier<TestEmployee> defaultEmployee = () ->
                new TestEmployee(0, "Default Employee", "Not Assigned", 0.0);

        return findEmployeeById(id).orElseGet(defaultEmployee);
    }

    // Task G: Demonstrate orElseThrow()
    public TestEmployee getEmployeeOrThrow(int id) {

        return findEmployeeById(id).orElseThrow(
                () -> new EmployeeNotFoundException(
                        "Employee with ID " + id + " not found!"
                )
        );
    }

    // Task H: Default employee method
    public TestEmployee getDefaultEmployee() {

        System.out.println("Creating default employee...");

        return new TestEmployee(
                0,
                "Default Employee",
                "Not Assigned",
                0.0
        );
    }

    // Bonus: Search employee by name
    public Optional<TestEmployee> findEmployeeByName(String name) {

        for (TestEmployee employee : employees) {

            if (employee.getName().equalsIgnoreCase(name)) {
                return Optional.of(employee);
            }
        }

        return Optional.empty();
    }
}

// ===============================
// Main Class
// ===============================
public class Day71 {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();

        System.out.println("================================");
        System.out.println("TASK A: findEmployeeById()");
        System.out.println("================================");

        Optional<TestEmployee> employee1 =
                service.findEmployeeById(101);

        System.out.println("Employee found: " + employee1);

        Optional<TestEmployee> employee2 =
                service.findEmployeeById(999);

        System.out.println("Missing employee: " + employee2);


        System.out.println("\n================================");
        System.out.println("TASK B: ofNullable()");
        System.out.println("================================");

        TestEmployee employee = new TestEmployee(
                101, "Rahul", "IT", 50000
        );

        Optional<String> name =
                service.getEmployeeName(employee);

        System.out.println("Employee name: " + name);

        Optional<String> nullName =
                service.getEmployeeName(null);

        System.out.println("Null employee name: " + nullName);


        System.out.println("\n================================");
        System.out.println("TASK C: ifPresent()");
        System.out.println("================================");

        service.findEmployeeById(101)
                .ifPresent(emp ->
                        System.out.println("Employee details: " + emp)
                );


        System.out.println("\n================================");
        System.out.println("TASK D: ifPresentOrElse()");
        System.out.println("================================");

        service.findEmployeeById(999)
                .ifPresentOrElse(
                        emp -> System.out.println(emp),
                        () -> System.out.println("Employee not found!")
                );


        System.out.println("\n================================");
        System.out.println("TASK E: orElse()");
        System.out.println("================================");

        TestEmployee employeeE =
                service.getEmployeeOrDefault(102);

        System.out.println("Employee: " + employeeE);


        System.out.println("\n================================");
        System.out.println("TASK F: orElseGet()");
        System.out.println("================================");

        TestEmployee employeeF =
                service.getEmployeeOrDefaultLazy(999);

        System.out.println("Employee: " + employeeF);


        System.out.println("\n================================");
        System.out.println("TASK G: orElseThrow()");
        System.out.println("================================");

        try {

            TestEmployee employeeG =
                    service.getEmployeeOrThrow(999);

            System.out.println("Employee: " + employeeG);

        } catch (EmployeeNotFoundException e) {

            System.out.println("Exception caught: " + e.getMessage());
        }


        System.out.println("\n================================");
        System.out.println("TASK H: Eager vs Lazy Evaluation");
        System.out.println("================================");

        Optional<TestEmployee> existingEmployee =
                Optional.of(new TestEmployee(
                        101, "Rahul", "IT", 50000
                ));

        System.out.println("\nUsing orElse():");

        TestEmployee eagerEmployee =
                existingEmployee.orElse(
                        service.getDefaultEmployee()
                );

        System.out.println("Result: " + eagerEmployee);


        System.out.println("\nUsing orElseGet():");

        TestEmployee lazyEmployee =
                existingEmployee.orElseGet(
                        () -> service.getDefaultEmployee()
                );

        System.out.println("Result: " + lazyEmployee);


        System.out.println("\n================================");
        System.out.println("BONUS: Search Employee By Name");
        System.out.println("================================");

        System.out.println("\nSearching for Priya:");

        service.findEmployeeByName("Priya")
                .ifPresentOrElse(
                        emp -> System.out.println("Found: " + emp),
                        () -> System.out.println("Employee not found!")
                );

        System.out.println("\nSearching for John:");

        service.findEmployeeByName("John")
                .ifPresentOrElse(
                        emp -> System.out.println("Found: " + emp),
                        () -> System.out.println("Employee not found!")
                );

        System.out.println("\n================================");
        System.out.println("PROGRAM COMPLETED SUCCESSFULLY");
        System.out.println("================================");
    }
}
