import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@FunctionalInterface
interface EmployeeCreator {
    TataEmployee create(int id, String name, double salary);
}

@FunctionalInterface
interface EmployeeNameCreator {
    TataEmployee create(String name);
}

class TataEmployee {

    int employeeId;
    String employeeName;
    double salary;

    public TataEmployee(String employeeName) {
        this.employeeName = employeeName;
    }

    public TataEmployee(
            int employeeId,
            String employeeName,
            double salary
    ) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + this.employeeId);
        System.out.println("Employee Name: " + this.employeeName);
        System.out.println("Employee Salary: " + this.salary);
    }
}


class EmployeeUtility {

    public static void displayEmployee(String name) {
        System.out.println("Employee Name: " + name);
    }

    public static int calculateBonus(int salary) {
        return salary * 10 / 100;
    }

    public static boolean isEligible(int age) {
        return age >= 18;
    }
}

class EmployeePrinter {

    public void printWelcome(String name) {
        System.out.println("Welcome to the company, " + name);
    }

    public void printDepartment(String department) {
        System.out.println("Department: " + department);
    }
}

public class Day66 {

    public static void main(String[] args) {

        Consumer<String> display = EmployeeUtility::displayEmployee;
        display.accept("Rahul");

        Function<Integer, Integer> bonus = EmployeeUtility::calculateBonus;
        System.out.println("Bonus: " + bonus.apply(50000));

        Predicate<Integer> eligible = EmployeeUtility::isEligible;
        System.out.println("Eligible: " + eligible.test(25));

        EmployeePrinter employeePrinter = new EmployeePrinter();

        Consumer<String> welcome = employeePrinter::printWelcome;
        welcome.accept("Priya");

        Consumer<String> department = employeePrinter::printDepartment;
        welcome.accept("IT");

        List<String> employees = Arrays.asList(
                "rahul",
                "priya",
                "amit",
                "sneha",
                "karan"
        );

        List<String> upperNames = employees.stream()
                .map(String::toUpperCase)
                .toList();
        upperNames.forEach(System.out::println);

        employees.stream()
                .sorted(String::compareToIgnoreCase)
                .forEach(System.out::println);

        Function<String, TataEmployee> employeeFunction =
                TataEmployee::new;

        TataEmployee emp1 = employeeFunction.apply("Rahul");
        emp1.displayDetails();

        EmployeeCreator creator = TataEmployee::new;
        TataEmployee emp2 = creator.create(101, "Priay", 50000);
        emp2.displayDetails();

        List<String> employeeNames = Arrays.asList(
                "Amit",
                "Rahul",
                "Ankit",
                "Priya",
                "Arjun",
                "Sneha"
        );

        employeeNames.forEach(System.out::println);

        employeeNames.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        employeeNames.stream()
                .sorted(String::compareToIgnoreCase)
                .forEach(System.out::println);

        employeeNames.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(System.out::println);

        List<String> names = Arrays.asList(
                "Rahul",
                "Priya",
                "Amit"
        );

        EmployeeNameCreator nameCreator = TataEmployee::new;

        List<TataEmployee> employeeList = names.stream()
                .map(nameCreator::create)
                .collect(Collectors.toList());

        employeeList.forEach(TataEmployee::displayDetails);

    }
}

/*

Q1. What is the difference between ClassName::methodName and objectName::methodName?

Answer:

ClassName::methodName references a static method or an instance method of an arbitrary object, depending on the method.

objectName::methodName references an instance method belonging to a particular existing object.

Example:


java
// Static method reference
Integer::parseInt

// Particular object instance method reference
System.out::println
Q2. Why is String::toUpperCase an arbitrary object instance method reference?

Answer:

Because the method is called on each String object supplied by the Stream.

For example:


java
List<String> names = Arrays.asList("rahul", "priya");

names.stream()
     .map(String::toUpperCase)
     .forEach(System.out::println);
Here, each String object becomes the target of the toUpperCase() method.

Q3. What is the purpose of ClassName::new?

Answer:

ClassName::new is a constructor reference.

It provides a shorter way to refer to a constructor without explicitly writing the new keyword inside a lambda expression.

Example:


java
Function<String, Employee> creator = Employee::new;

Employee emp = creator.apply("Rahul");
It creates an Employee object using the matching constructor.

Q4. Can a constructor reference be used with Supplier? Explain with an example.

Answer:

Yes. A constructor reference can be used with Supplier when the constructor does not require any arguments.

Example:


java
class Employee {

    public Employee() {
        System.out.println("Employee Created");
    }
}

Supplier<Employee> supplier = Employee::new;

Employee emp = supplier.get();
Supplier does not accept any input but returns an Employee object.

Q5. Why can't every lambda expression be replaced with a method reference?

Answer:

Every lambda expression cannot be replaced with a method reference because a method reference can only refer to an existing method or constructor that matches the functional interface's requirements.

For example:


java
// Lambda expression
Predicate<String> p =
    name -> name.startsWith("A");
This condition is expressed through a lambda. There isn't a direct existing method reference that expresses this exact condition without additional logic.

Therefore, lambdas are sometimes necessary.

 */