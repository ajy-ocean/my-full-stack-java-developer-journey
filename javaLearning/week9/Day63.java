
public class Day63 {

    public static void main(String[] args) {

        // =====================================
        // PART C - ENUM BUILT-IN METHODS
        // =====================================

        System.out.println("===== Employee Roles =====");

        for (EmployeeRole role : EmployeeRole.values()) {
            System.out.println(role);
        }

        System.out.println("======");

        EmployeeRole managerRole = EmployeeRole.valueOf("MANAGER");
        System.out.println(managerRole);

        System.out.println("======");

        System.out.println(EmployeeRole.MANAGER.name());

        System.out.println("======");

        System.out.println(EmployeeRole.MANAGER.ordinal());

        System.out.println("======");

        try {
            EmployeeRole invalidRole = EmployeeRole.valueOf("manager");
            System.out.println(invalidRole);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid role: " + e.getMessage());
        }


        // =====================================
        // PART D - SWITCH WITH ENUM
        // =====================================

        System.out.println("\n===== Order Tracking =====");

        trackOrder(OrderStatus.PENDING);
        trackOrder(OrderStatus.SHIPPED);
        trackOrder(OrderStatus.DELIVERED);


        // =====================================
        // PART E - SPOTIFY EMPLOYEES
        // =====================================

        System.out.println("\n===== Employee Details =====");

        JioEmployee emp1 =
                new JioEmployee(101, "Rahul", 75000, EmployeeRole.ADMIN);

        JioEmployee emp2 =
                new JioEmployee(102, "Amit", 55000, EmployeeRole.DEVELOPER);

        JioEmployee emp3 =
                new JioEmployee(103, "Priya", 45000, EmployeeRole.TESTER);

        emp1.displayEmployee();
        emp2.displayEmployee();
        emp3.displayEmployee();


        // =====================================
        // BONUS - OPERATION ENUM
        // =====================================

        System.out.println("\n===== Mathematical Operations =====");

        System.out.println("Addition: " +
                Operation.ADD.calculate(20, 5));

        System.out.println("Subtraction: " +
                Operation.SUBTRACT.calculate(20, 5));

        System.out.println("Multiplication: " +
                Operation.MULTIPLY.calculate(20, 5));

        System.out.println("Division: " +
                Operation.DIVIDE.calculate(20, 5));
    }


    // =====================================
    // PART D - TRACK ORDER METHOD
    // =====================================

    static void trackOrder(OrderStatus status) {

        switch (status) {

            case PENDING:
                System.out.println("Your order is waiting for confirmation.");
                break;

            case CONFIRMED:
                System.out.println("Your order has been confirmed.");
                break;

            case SHIPPED:
                System.out.println("Your order is on the way.");
                break;

            case DELIVERED:
                System.out.println("Your order has been delivered.");
                break;

            case CANCELLED:
                System.out.println("Your order has been cancelled.");
                break;
        }
    }
}


// =====================================
// PART A - EMPLOYEE ROLE ENUM
// =====================================

enum EmployeeRole {

    ADMIN(4),
    MANAGER(3),
    DEVELOPER(2),
    TESTER(1);

    private int accessLevel;

    EmployeeRole(int accessLevel) {
        this.accessLevel = accessLevel;
    }

    public int getAccessLevel() {
        return this.accessLevel;
    }
}


// =====================================
// PART B - ORDER STATUS ENUM
// =====================================

enum OrderStatus {

    PENDING("Order is waiting for confirmation"),
    CONFIRMED("Order has been confirmed"),
    SHIPPED("Order is on the way"),
    DELIVERED("Order has been delivered"),
    CANCELLED("Order has been cancelled");

    private String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }
}


// =====================================
// PART E - SPOTIFY EMPLOYEE CLASS
// =====================================

class JioEmployee {

    private int id;
    private String name;
    private double salary;
    private EmployeeRole role;

    JioEmployee(int id, String name, double salary,
                    EmployeeRole role) {

        this.id = id;
        this.name = name;
        this.salary = salary;
        this.role = role;
    }

    public void displayEmployee() {

        System.out.println("--------------------");

        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
        System.out.println("Employee Role: " + role);

        System.out.println("Access Level: " +
                role.getAccessLevel());

        System.out.println("--------------------");
    }
}


// =====================================
// BONUS - OPERATION ENUM
// =====================================

enum Operation {

    ADD {
        @Override
        public int calculate(int a, int b) {
            return a + b;
        }
    },

    SUBTRACT {
        @Override
        public int calculate(int a, int b) {
            return a - b;
        }
    },

    MULTIPLY {
        @Override
        public int calculate(int a, int b) {
            return a * b;
        }
    },

    DIVIDE {
        @Override
        public int calculate(int a, int b) {
            return a / b;
        }
    };

    public abstract int calculate(int a, int b);
}


/*
=========================================
PART F - CONCEPTUAL QUESTIONS
=========================================

1. What is the difference between an enum and a String?

   String can store any sequence of characters.
   Enum contains a fixed set of predefined constants.

   Example:
   String role = "MANAGER";

   EmployeeRole role = EmployeeRole.MANAGER;

   Enum provides type safety and prevents invalid values.


2. Why are enum constructors not public or protected?

   Enum constructors cannot be public or protected because
   enum constants are the only instances that can be created.

   Java controls enum object creation internally.


3. What is the difference between values() and valueOf()?

   values():
   Returns an array containing all enum constants.

   valueOf():
   Converts a matching String into an enum constant.

   Example:
   EmployeeRole.values();

   EmployeeRole.valueOf("MANAGER");


4. Why should we avoid using ordinal() as a permanent database ID?

   ordinal() returns the position of an enum constant,
   starting from zero.

   If we change the order of enum constants,
   their ordinal values will also change.

   Therefore, ordinal() is not suitable for permanent IDs.

   We should use an explicit ID field instead.


5. Can an enum implement an interface? Explain.

   Yes. An enum can implement one or more interfaces.

   Example:

   interface Printable {
       void print();
   }

   enum Status implements Printable {
       ACTIVE,
       INACTIVE;

       public void print() {
           System.out.println(this);
       }
   }

   Each enum constant can use the implemented interface method.
*/
