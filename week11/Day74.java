
class Day74Employee {

    private int id;
    private String name;
    private String department;
    private double salary;

    public Day74Employee(int id, String name,
                         String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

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
        return "Employee ID: " + id +
                ", Name: " + name +
                ", Department: " + department +
                ", Salary: " + salary;
    }
}


// PART 2A: Employee Registration Thread

class TCSEmployeeRegistrationThread extends Thread {

    private Day74Employee employee;

    public TCSEmployeeRegistrationThread(Day74Employee employee) {
        super("Employee-Registration");
        this.employee = employee;
    }

    @Override
    public void run() {

        System.out.println(getName() +
                " started for " + employee.getName());

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println(
                "Employee registration completed."
        );
    }
}


// PART 2B: Salary Report Thread

class SalaryReportThread extends Thread {

    private Day74Employee employee;

    public SalaryReportThread(Day74Employee employee) {
        super("Salary-Report");
        this.employee = employee;
    }

    @Override
    public void run() {

        System.out.println(getName() + " started.");

        System.out.println("\n----- SALARY REPORT -----");
        System.out.println("Employee ID: " + employee.getId());
        System.out.println("Name: " + employee.getName());
        System.out.println("Department: " + employee.getDepartment());
        System.out.println("Salary: " + employee.getSalary());

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("Salary report generated successfully.");
    }
}


// PART 2C: Welcome Email Runnable

class WelcomeEmailTask implements Runnable {

    private Day74Employee employee;

    public WelcomeEmailTask(Day74Employee employee) {
        this.employee = employee;
    }

    @Override
    public void run() {

        System.out.println(
                Thread.currentThread().getName()
                        + " started."
        );

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println(
                "Welcome email sent to " + employee.getName()
        );
    }
}


// PART 3: Thread Lifecycle Demonstration

class ThreadLifecycleDemo {

    public static void demonstrate() {

        System.out.println("\n===== THREAD LIFECYCLE DEMO =====");

        Thread t1 = new Thread(() -> {

            System.out.println("Lifecycle task started.");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            System.out.println("Lifecycle task completed.");

        }, "Lifecycle-Thread");

        System.out.println("Before start: " + t1.getState());

        t1.start();

        System.out.println("After start: " + t1.getState());

        System.out.println("Is alive: " + t1.isAlive());

        try {
            t1.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Lifecycle demo interrupted.");
            return;
        }

        System.out.println("After join: " + t1.getState());

        System.out.println("Is alive: " + t1.isAlive());
    }
}


// PART 4: Thread Priority Demonstration

class ThreadPriorityDemo {

    public static void demonstrate() {

        System.out.println("\n===== THREAD PRIORITY DEMO =====");

        Thread low = new Thread(() -> {
            System.out.println(
                    Thread.currentThread().getName() + " executing."
            );
        }, "LowPriorityTask");

        Thread normal = new Thread(() -> {
            System.out.println(
                    Thread.currentThread().getName() + " executing."
            );
        }, "NormalPriorityTask");

        Thread high = new Thread(() -> {
            System.out.println(
                    Thread.currentThread().getName() + " executing."
            );
        }, "HighPriorityTask");

        low.setPriority(Thread.MIN_PRIORITY);
        normal.setPriority(Thread.NORM_PRIORITY);
        high.setPriority(Thread.MAX_PRIORITY);

        System.out.println(low.getName() + ": " + low.getPriority());
        System.out.println(normal.getName() + ": " + normal.getPriority());
        System.out.println(high.getName() + ": " + high.getPriority());

        low.start();
        normal.start();
        high.start();

        try {
            low.join();
            normal.join();
            high.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Priority demo interrupted.");
        }
    }
}


// BONUS: Task Monitoring Thread

class TaskMonitoringThread extends Thread {

    private Thread[] tasks;

    public TaskMonitoringThread(Thread[] tasks) {
        super("Task-Monitor");
        this.tasks = tasks;
    }

    @Override
    public void run() {

        while (true) {

            boolean anyAlive = false;

            System.out.println("\n----- TASK MONITORING -----");

            for (Thread task : tasks) {

                System.out.println(
                        task.getName()
                                + " | Alive: " + task.isAlive()
                                + " | State: " + task.getState()
                );

                if (task.isAlive()) {
                    anyAlive = true;
                }
            }

            if (!anyAlive) {
                System.out.println("All tasks have terminated.");
                break;
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}


// MAIN CLASS

public class Day74 {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" DAY 74 - EMPLOYEE TASK PROCESSING");
        System.out.println("==================================");

        // PART 1: Create Employee

        Day74Employee employee = new Day74Employee(
                101,
                "Rahul",
                "Backend Development",
                55000
        );

        System.out.println("\nEmployee Details:");
        System.out.println(employee);


        // PART 2: Create Three Independent Tasks

        TCSEmployeeRegistrationThread registration =
                new TCSEmployeeRegistrationThread(employee);

        SalaryReportThread salary =
                new SalaryReportThread(employee);

        Thread email = new Thread(
                new WelcomeEmailTask(employee),
                "Welcome-Email"
        );


        // PART 5: Print Initial Thread States

        System.out.println("\n===== INITIAL THREAD STATES =====");

        System.out.println(
                registration.getName() + ": "
                        + registration.getState()
        );

        System.out.println(
                salary.getName() + ": "
                        + salary.getState()
        );

        System.out.println(
                email.getName() + ": "
                        + email.getState()
        );


        // Start All Three Threads

        System.out.println("\n===== STARTING EMPLOYEE TASKS =====");

        registration.start();
        salary.start();
        email.start();


        // Check isAlive()

        System.out.println("\n===== THREAD ALIVE STATUS =====");

        System.out.println(
                registration.getName() + ": "
                        + registration.isAlive()
        );

        System.out.println(
                salary.getName() + ": "
                        + salary.isAlive()
        );

        System.out.println(
                email.getName() + ": "
                        + email.isAlive()
        );


        // BONUS: Start Monitoring Thread

        Thread[] tasks = {
                registration,
                salary,
                email
        };

        TaskMonitoringThread monitor =
                new TaskMonitoringThread(tasks);

        monitor.start();


        // PART 5: Wait for All Three Threads

        System.out.println("\nMain thread waiting for tasks...");

        try {

            registration.join();
            salary.join();
            email.join();

            monitor.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Main thread interrupted. Exiting."
            );

            return;
        }


        // Final Thread States

        System.out.println("\n===== FINAL THREAD STATES =====");

        System.out.println(
                registration.getName() + ": "
                        + registration.getState()
        );

        System.out.println(
                salary.getName() + ": "
                        + salary.getState()
        );

        System.out.println(
                email.getName() + ": "
                        + email.getState()
        );


        // Final Completion Message

        System.out.println("\n==================================");
        System.out.println("All employee tasks completed");
        System.out.println("Application completed successfully.");
        System.out.println("==================================");


        // PART 3: Lifecycle Demonstration

        ThreadLifecycleDemo.demonstrate();


        // PART 4: Priority Demonstration

        ThreadPriorityDemo.demonstrate();
    }
}
