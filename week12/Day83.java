import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class Day83 {

    // ============================================================
    // EMPLOYEE CLASS
    // ============================================================
    static class Employee {

        private int id;
        private String name;

        public Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public void display() {
            System.out.println("Employee ID: " + id + ", Name: " + name);
        }
    }


    // ============================================================
    // PART 2 - GARBAGE COLLECTION DEMO
    // ============================================================
    static class GarbageCollectionDemo {

        public static void run() {

            System.out.println("\n========================================");
            System.out.println("PART 2 - GARBAGE COLLECTION");
            System.out.println("========================================");

            List<Employee> employees = new ArrayList<>();

            // Creating several Employee objects.
            Employee emp1 = new Employee(101, "Rahul");
            Employee emp2 = new Employee(102, "Amit");
            Employee emp3 = new Employee(103, "Priya");
            Employee emp4 = new Employee(104, "Sneha");

            // Storing references in a collection.
            employees.add(emp1);
            employees.add(emp2);
            employees.add(emp3);
            employees.add(emp4);

            System.out.println("\nEmployees stored in collection:");
            System.out.println("Number of employees: " + employees.size());

            for (Employee employee : employees) {
                employee.display();
            }

            // Removing references from the collection.
            employees.remove(emp1);
            employees.remove(emp2);

            System.out.println("\nAfter removing two employees:");
            System.out.println("Number of employees: " + employees.size());

            /*
             * emp1 and emp2 still contain strong references.
             * Therefore, those objects are still reachable.
             */
            System.out.println("\nemp1 and emp2 still have references in local variables.");
            System.out.println("Therefore, those objects are still reachable.");

            // Now remove the remaining references.
            emp1 = null;
            emp2 = null;

            /*
             * At this point, the objects originally referenced by emp1
             * and emp2 have no strong references from this method.
             *
             * They are eligible for garbage collection, but GC is not
             * guaranteed to happen immediately.
             */

            System.out.println("\nemp1 and emp2 are now set to null.");
            System.out.println("Their objects may now be eligible for garbage collection.");

            // Remove remaining objects from the collection.
            employees.clear();

            emp3 = null;
            emp4 = null;

            System.out.println("\nCollection cleared.");
            System.out.println("All Employee objects created in this demo may now be");
            System.out.println("eligible for garbage collection.");

            /*
             * System.gc() is only a REQUEST to the JVM.
             * It does NOT guarantee that garbage collection will happen.
             */
            System.out.println("\nRequesting garbage collection using System.gc()...");
            System.gc();

            System.out.println("GC was requested, but the JVM decides when/if");
            System.out.println("garbage collection actually occurs.");

            System.out.println("\nImportant:");
            System.out.println("- Garbage collection is automatic.");
            System.out.println("- An object becomes eligible when it is no longer reachable.");
            System.out.println("- System.gc() does not guarantee immediate collection.");
        }
    }


    // ============================================================
    // PART 3 - STATIC REFERENCES AND MEMORY RETENTION
    // ============================================================
    static class MemoryRetentionDemo {

        /*
         * Static collection belongs to the class rather than to an
         * individual object.
         *
         * As long as this collection contains Employee references,
         * those Employee objects remain reachable.
         */
        private static final List<Employee> staticEmployees = new ArrayList<>();

        public static void run() {

            System.out.println("\n========================================");
            System.out.println("PART 3 - STATIC MEMORY RETENTION");
            System.out.println("========================================");

            // Adding Employee objects to static collection.
            staticEmployees.add(new Employee(201, "Rohan"));
            staticEmployees.add(new Employee(202, "Karan"));
            staticEmployees.add(new Employee(203, "Neha"));
            staticEmployees.add(new Employee(204, "Pooja"));

            System.out.println("\nEmployees stored in static collection:");
            System.out.println("Number of employees: " + staticEmployees.size());

            for (Employee employee : staticEmployees) {
                employee.display();
            }

            System.out.println("\nThe static collection is holding references to these objects.");
            System.out.println("Therefore, these objects remain reachable.");

            // Remove one object.
            staticEmployees.remove(0);

            System.out.println("\nAfter removing one employee:");
            System.out.println("Employees remaining: " + staticEmployees.size());

            /*
             * The removed Employee object is no longer referenced by
             * this static collection.
             *
             * If there are no other references to it, it may become
             * eligible for garbage collection.
             */

            // Clear the entire collection.
            staticEmployees.clear();

            System.out.println("\nAfter clearing static collection:");
            System.out.println("Employees remaining: " + staticEmployees.size());

            System.out.println("\nMemory concept:");
            System.out.println("Clearing the collection removes its references");
            System.out.println("to the Employee objects.");

            System.out.println("\nSpring Boot relevance:");
            System.out.println("An unbounded static collection in a long-running");
            System.out.println("Spring Boot application can continuously retain");
            System.out.println("objects and potentially cause memory problems.");
            System.out.println("This can eventually contribute to OutOfMemoryError.");

            /*
             * We deliberately do NOT create enough objects to exhaust
             * the computer's memory.
             */
        }
    }


    // ============================================================
    // PART 4 - STACK MEMORY AND RECURSION
    // ============================================================
    static class StackDemo {

        public static void run() {

            System.out.println("\n========================================");
            System.out.println("PART 4 - STACK MEMORY AND RECURSION");
            System.out.println("========================================");

            System.out.println("\nStarting method call demonstration...");

            firstMethod();

            System.out.println("\nMethod call demonstration completed.");

            // Demonstrating factorial recursion.
            int number = 5;

            System.out.println("\nCalculating factorial of " + number + "...");

            long result = factorial(number);

            System.out.println("Factorial of " + number + " = " + result);

            System.out.println("\nStack concept:");
            System.out.println("Each method call creates a stack frame.");
            System.out.println("When a method returns, its stack frame is removed.");

            System.out.println("\nRecursion concept:");
            System.out.println("A recursive method calls itself.");
            System.out.println("A base condition is required to stop recursion.");

            System.out.println("\nIf recursion becomes too deep,");
            System.out.println("the JVM can throw StackOverflowError.");

            System.out.println("This program does NOT create uncontrolled recursion.");
        }

        static void firstMethod() {

            System.out.println("Entering firstMethod()");

            secondMethod();

            System.out.println("Returning from firstMethod()");
        }

        static void secondMethod() {

            System.out.println("Entering secondMethod()");

            thirdMethod();

            System.out.println("Returning from secondMethod()");
        }

        static void thirdMethod() {

            System.out.println("Entering thirdMethod()");

            System.out.println("Executing thirdMethod()");

            System.out.println("Returning from thirdMethod()");
        }

        /*
         * Recursive factorial method.
         *
         * Base condition:
         * factorial(0) = 1
         *
         * Recursive condition:
         * factorial(n) = n * factorial(n - 1)
         */
        static long factorial(int n) {

            if (n == 0 || n == 1) {
                return 1;
            }

            return n * factorial(n - 1);
        }
    }


    // ============================================================
    // PART 5 - JVM RUNTIME INFORMATION
    // ============================================================
    static class JVMInformation {

        public static void run() {

            System.out.println("\n========================================");
            System.out.println("PART 5 - JVM RUNTIME INFORMATION");
            System.out.println("========================================");

            Runtime runtime = Runtime.getRuntime();

            long processors = runtime.availableProcessors();

            long maxMemory = runtime.maxMemory();

            long totalMemory = runtime.totalMemory();

            long freeMemory = runtime.freeMemory();

            long usedMemory = totalMemory - freeMemory;

            System.out.println("\nJVM Information:");

            System.out.println("----------------------------------------");

            System.out.println("Available Processors: "
                    + processors);

            System.out.println("Maximum Heap Memory: "
                    + bytesToMB(maxMemory) + " MB");

            System.out.println("Total Allocated Heap Memory: "
                    + bytesToMB(totalMemory) + " MB");

            System.out.println("Free Heap Memory: "
                    + bytesToMB(freeMemory) + " MB");

            System.out.println("Approximate Used Heap Memory: "
                    + bytesToMB(usedMemory) + " MB");

            System.out.println("----------------------------------------");

            System.out.println("\nJava Version: "
                    + System.getProperty("java.version"));

            System.out.println("JVM Name: "
                    + System.getProperty("java.vm.name"));

            System.out.println("Operating System: "
                    + System.getProperty("os.name"));

            System.out.println("\nMemory explanation:");

            System.out.println("\n1. Maximum Memory:");
            System.out.println("The maximum amount of heap memory that");
            System.out.println("the JVM is allowed to use.");

            System.out.println("\n2. Total Allocated Heap Memory:");
            System.out.println("The amount of heap memory currently allocated");
            System.out.println("by the JVM from the operating system.");

            System.out.println("\n3. Free Heap Memory:");
            System.out.println("The unused portion of the currently allocated heap.");

            System.out.println("\n4. Approximate Used Heap Memory:");
            System.out.println("Total allocated heap - free heap.");

            System.out.println("\nNote:");
            System.out.println("These values can change while the program runs.");
        }

        private static long bytesToMB(long bytes) {

            return bytes / (1024 * 1024);
        }
    }


    // ============================================================
    // PART 6 - INTEGRATED JVM MEMORY SIMULATION
    // ============================================================
    static class MemorySimulation {

        public static void run() {

            System.out.println("\n========================================");
            System.out.println("PART 6 - INTEGRATED JVM MEMORY SIMULATION");
            System.out.println("========================================");

            Runtime runtime = Runtime.getRuntime();

            System.out.println("\nHeap information BEFORE creating employees:");

            printMemoryInfo(runtime);

            // Main employee collection.
            ArrayList<Employee> employees = new ArrayList<>();

            // Generate 100 Employee objects.
            for (int i = 1; i <= 100; i++) {

                employees.add(
                        new Employee(
                                i,
                                "Employee-" + i
                        )
                );
            }

            System.out.println("\nCreated 100 Employee objects.");

            System.out.println("Number of employees in original collection: "
                    + employees.size());

            // Second collection that retains selected employees.
            ArrayList<Employee> selectedEmployees = new ArrayList<>();

            /*
             * Store selected Employee references in another collection.
             *
             * These references will keep the selected Employee objects
             * reachable even after the original collection is cleared.
             */
            for (int i = 0; i < employees.size(); i += 10) {

                selectedEmployees.add(employees.get(i));
            }

            System.out.println("\nSelected employees stored in second collection: "
                    + selectedEmployees.size());

            System.out.println("\nSelected employees:");

            for (Employee employee : selectedEmployees) {
                employee.display();
            }

            System.out.println("\nRemoving some references from original collection...");

            // Remove first 50 employee references.
            for (int i = 0; i < 50; i++) {

                employees.set(i, null);
            }

            System.out.println("First 50 references in original collection set to null.");

            /*
             * Some Employee objects may still be reachable because
             * selectedEmployees contains references to selected objects.
             */

            System.out.println("\nClearing original collection...");

            employees.clear();

            System.out.println("Original collection size: "
                    + employees.size());

            System.out.println("Selected collection size: "
                    + selectedEmployees.size());

            System.out.println("\nHeap information AFTER clearing original collection:");

            printMemoryInfo(runtime);

            System.out.println("\nReachability explanation:");

            System.out.println("The original collection no longer references");
            System.out.println("the Employee objects.");

            System.out.println("\nHowever, selectedEmployees still contains");
            System.out.println("references to selected Employee objects.");

            System.out.println("\nTherefore, selected Employee objects may");
            System.out.println("still be reachable.");

            System.out.println("\nImportant:");
            System.out.println("Removing references does not mean that heap memory");
            System.out.println("will immediately decrease.");

            System.out.println("Garbage collection is controlled by the JVM.");

            /*
             * Requesting GC is optional.
             * It is NOT guaranteed to run immediately.
             */
            System.out.println("\nRequesting garbage collection...");

            System.gc();

            System.out.println("GC requested.");

            System.out.println("\nHeap information AFTER GC request:");

            printMemoryInfo(runtime);

            System.out.println("\nSpring Boot connection:");

            System.out.println("Imagine a Spring Boot service storing unnecessary");
            System.out.println("request data inside a long-lived collection.");

            System.out.println("If those references are never removed,");
            System.out.println("objects can remain reachable for a long time.");

            System.out.println("This can increase memory usage and potentially");
            System.out.println("cause memory-related problems.");

            // Finally clear selected employees.
            selectedEmployees.clear();

            System.out.println("\nSelected employee collection cleared.");

            System.out.println("At this point, assuming no other strong references");
            System.out.println("exist, those Employee objects may become eligible");
            System.out.println("for garbage collection.");
        }

        private static void printMemoryInfo(Runtime runtime) {

            long totalMemory = runtime.totalMemory();

            long freeMemory = runtime.freeMemory();

            long usedMemory = totalMemory - freeMemory;

            long maxMemory = runtime.maxMemory();

            System.out.println("----------------------------------------");

            System.out.println("Used Heap: "
                    + bytesToMB(usedMemory) + " MB");

            System.out.println("Free Heap: "
                    + bytesToMB(freeMemory) + " MB");

            System.out.println("Total Heap: "
                    + bytesToMB(totalMemory) + " MB");

            System.out.println("Maximum Heap: "
                    + bytesToMB(maxMemory) + " MB");

            System.out.println("----------------------------------------");
        }

        private static long bytesToMB(long bytes) {

            return bytes / (1024 * 1024);
        }
    }


    // ============================================================
    // BONUS - WEAK REFERENCE DEMO
    // ============================================================
    static class WeakReferenceDemo {

        public static void run() {

            System.out.println("\n========================================");
            System.out.println("BONUS - WEAKREFERENCE DEMO");
            System.out.println("========================================");

            /*
             * Create an Employee object with a strong reference.
             */
            Employee employee = new Employee(999, "Weak Employee");

            /*
             * WeakReference does not prevent the object from being
             * garbage collected.
             */
            WeakReference<Employee> weakReference =
                    new WeakReference<>(employee);

            System.out.println("\nBefore removing strong reference:");

            Employee employeeFromWeakReference = weakReference.get();

            if (employeeFromWeakReference != null) {

                employeeFromWeakReference.display();

            } else {

                System.out.println("Employee object is no longer available.");
            }

            /*
             * Remove the strong reference.
             */
            employee = null;

            System.out.println("\nStrong reference has been removed.");

            System.out.println("Requesting garbage collection...");

            System.gc();

            /*
             * IMPORTANT:
             *
             * weakReference.get() may return either:
             *
             * 1. The Employee object
             * 2. null
             *
             * depending on whether the JVM has actually reclaimed it.
             */

            Employee employeeAfterGC = weakReference.get();

            System.out.println("\nChecking WeakReference:");

            if (employeeAfterGC != null) {

                System.out.println("Employee still exists.");
                System.out.println("Garbage collection has not reclaimed it yet.");

                employeeAfterGC.display();

            } else {

                System.out.println("Employee has been garbage collected.");
                System.out.println("WeakReference.get() returned null.");
            }

            System.out.println("\nImportant:");
            System.out.println("WeakReference does not guarantee when an object");
            System.out.println("will be garbage collected.");

            System.out.println("Never write program logic that assumes");
            System.out.println("System.gc() must immediately collect the object.");
        }
    }


    // ============================================================
    // MAIN METHOD
    // ============================================================
    public static void main(String[] args) {

        System.out.println("================================================");
        System.out.println("       DAY 83 - JVM MEMORY MANAGEMENT");
        System.out.println("================================================");

        System.out.println("\nStarting all JVM demonstrations...");


        // ========================================================
        // PART 1 - OBJECT REFERENCES AND HEAP MEMORY
        // ========================================================

        System.out.println("\n========================================");
        System.out.println("PART 1 - OBJECT REFERENCES & HEAP");
        System.out.println("========================================");

        // Create first Employee object.
        Employee employee1 =
                new Employee(1, "Rahul");

        // Create second Employee object.
        Employee employee2 =
                new Employee(2, "Amit");

        /*
         * employee3 is another reference pointing to the SAME
         * Employee object referenced by employee1.
         */
        Employee employee3 = employee1;

        System.out.println("\nInitial Employee details:");

        System.out.println("\nemployee1:");
        employee1.display();

        System.out.println("\nemployee2:");
        employee2.display();

        System.out.println("\nemployee3:");
        employee3.display();

        System.out.println("\nemployee1 and employee3 point to the same object.");

        // Modify the object through employee3.
        System.out.println("\nModifying employee through employee3...");

        /*
         * Employee fields are private, so for this demonstration
         * we create a new object to show reference behavior.
         *
         * Instead of directly modifying the name, we can demonstrate
         * that employee3 accesses the same object by displaying it.
         */

        System.out.println("\nEmployee accessed through employee3:");
        employee3.display();

        System.out.println("\nSetting employee1 = null...");

        employee1 = null;

        /*
         * employee3 still points to the Employee object.
         *
         * Therefore, the object is still reachable.
         */
        System.out.println("\nemployee3 can still access the object:");

        employee3.display();

        System.out.println("\nemployee1 is now null.");
        System.out.println("But employee3 still contains a reference to the object.");

        // Finally remove the third reference.
        System.out.println("\nSetting employee3 = null...");

        employee3 = null;

        /*
         * At this point, assuming no other references exist,
         * the first Employee object may become eligible for GC.
         */

        System.out.println("employee3 is now null.");

        System.out.println("The first Employee object may now be eligible");
        System.out.println("for garbage collection.");

        /*
         * employee2 is still reachable here because it still has
         * a strong reference.
         */
        System.out.println("\nemployee2 is still reachable:");

        employee2.display();

        System.out.println("\nPart 1 completed.");


        // ========================================================
        // PART 2
        // ========================================================

        GarbageCollectionDemo.run();


        // ========================================================
        // PART 3
        // ========================================================

        MemoryRetentionDemo.run();


        // ========================================================
        // PART 4
        // ========================================================

        StackDemo.run();


        // ========================================================
        // PART 5
        // ========================================================

        JVMInformation.run();


        // ========================================================
        // PART 6
        // ========================================================

        MemorySimulation.run();


        // ========================================================
        // BONUS
        // ========================================================

        WeakReferenceDemo.run();


        // ========================================================
        // COMPLETION
        // ========================================================

        System.out.println("\n================================================");
        System.out.println("       DAY 83 PRACTICAL COMPLETED");
        System.out.println("================================================");

        System.out.println("\nCovered:");

        System.out.println("1. Object References and Heap Memory");
        System.out.println("2. Object Reachability and Garbage Collection");
        System.out.println("3. Static References and Memory Retention");
        System.out.println("4. Stack Memory and Recursion");
        System.out.println("5. JVM Runtime Information");
        System.out.println("6. Integrated JVM Memory Simulation");
        System.out.println("Bonus. WeakReference");

        System.out.println("\nAll demonstrations completed safely.");
    }
}