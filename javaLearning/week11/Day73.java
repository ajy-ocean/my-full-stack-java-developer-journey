class Day73Employee {

    private int id;
    private String name;
    private String department;
    private double salary;

    // Parameterized constructor
    public Day73Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    @Override
    public String toString() {
        return "Employee{id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary + '}';
    }
}


// TASK 2: Extending Thread
class EmployeeRegistrationThread extends Thread {

    private String employeeName;

    public EmployeeRegistrationThread(String employeeName) {
        this.employeeName = employeeName;
    }

    @Override
    public void run() {
        System.out.println("Registering employee: " + employeeName);

        System.out.println("Registration executed by: " +
                Thread.currentThread().getName());
    }
}


// TASK 3: Implementing Runnable
class SalaryProcessingTask implements Runnable {

    private Day73Employee employee;

    public SalaryProcessingTask(Day73Employee employee) {
        this.employee = employee;
    }

    @Override
    public void run() {
        System.out.println("Processing salary for: " +
                employee.getName());

        System.out.println("Employee salary: " +
                employee.getSalary());

        System.out.println("Salary processing executed by: " +
                Thread.currentThread().getName());
    }
}


// TASK 5: Multiple threads
class ReportGenerationThread extends Thread {

    @Override
    public void run() {
        System.out.println("Task: Employee Report Generation");

        System.out.println("Executed by: " +
                Thread.currentThread().getName());

        System.out.println("Report generation completed.");
    }
}


// TASK 6: Demonstrating start() vs run()
class StartRunDemo extends Thread {

    @Override
    public void run() {
        System.out.println("Executing on: " +
                Thread.currentThread().getName());
    }
}


// TASK 7: Thread naming
class OrderProcessingThread extends Thread {

    @Override
    public void run() {
        System.out.println("Processing customer order");

        System.out.println("Executed by: " +
                Thread.currentThread().getName());
    }
}

class EmailNotificationThread extends Thread {

    @Override
    public void run() {
        System.out.println("Sending email notification");

        System.out.println("Executed by: " +
                Thread.currentThread().getName());
    }
}


// MAIN CLASS
public class Day73 {

    public static void main(String[] args) {

        // TASK 1: Create Employee
        System.out.println("\n===== TASK 1: EMPLOYEE DETAILS =====");

        Day73Employee employee =
                new Day73Employee(101, "Rahul", "IT", 55000.0);

        System.out.println(employee);


        // TASK 2: Extending Thread
        System.out.println("\n===== TASK 2: EMPLOYEE REGISTRATION =====");

        EmployeeRegistrationThread registration =
                new EmployeeRegistrationThread("Rahul");

        registration.setName("Employee-Registration");

        registration.start();


        // TASK 3 and 4: Runnable and Thread
        System.out.println("\n===== TASK 3 & 4: SALARY PROCESSING =====");

        SalaryProcessingTask salaryTask =
                new SalaryProcessingTask(employee);

        Thread salaryThread = new Thread(salaryTask);

        salaryThread.setName("Salary-Processing");

        salaryThread.start();


        // TASK 5: Multiple threads
        System.out.println("\n===== TASK 5: MULTIPLE THREADS =====");

        Thread registration2 = new Thread(() -> {
            System.out.println("Task: Employee Registration");
            System.out.println("Executed by: " +
                    Thread.currentThread().getName());
            System.out.println("Registration completed.");
        });

        Thread salary2 = new Thread(() -> {
            System.out.println("Task: Salary Processing");
            System.out.println("Executed by: " +
                    Thread.currentThread().getName());
            System.out.println("Salary processing completed.");
        });

        ReportGenerationThread report =
                new ReportGenerationThread();

        registration2.setName("Registration-Thread");
        salary2.setName("Salary-Thread");
        report.setName("Report-Thread");

        registration2.start();
        salary2.start();
        report.start();


        // TASK 6: start() vs run()
        System.out.println("\n===== TASK 6: START VS RUN =====");

        StartRunDemo demo = new StartRunDemo();

        demo.run();    // Executes on main thread

        demo.start();  // Starts a new thread


        // TASK 7: Thread naming
        System.out.println("\n===== TASK 7: THREAD NAMING =====");

        OrderProcessingThread order =
                new OrderProcessingThread();

        EmailNotificationThread email =
                new EmailNotificationThread();

        order.setName("Order-Processing");
        email.setName("Email-Notification");

        order.start();
        email.start();


        // BONUS: Runnable using Lambda
        System.out.println("\n===== BONUS: LAMBDA RUNNABLE =====");

        Runnable reportTask = () -> {

            System.out.println("Generating employee report");

            System.out.println("Executed by: " +
                    Thread.currentThread().getName());
        };

        Thread reportGenerator = new Thread(reportTask);

        reportGenerator.setName("Report-Generator");

        reportGenerator.start();


        System.out.println("\n===== MAIN METHOD COMPLETED =====");
    }
}
