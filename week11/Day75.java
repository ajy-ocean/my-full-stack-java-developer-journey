
public class Day75 {

    // ==========================================
    // PART 1 & 4: BANK ACCOUNT WITH SYNCHRONIZATION
    // ==========================================

    static class Day75BankAccount {

        private int accountNumber;
        private String accountHolder;
        private double balance;

        public Day75BankAccount(int accountNumber,
                                String accountHolder,
                                double balance) {

            this.accountNumber = accountNumber;
            this.accountHolder = accountHolder;
            this.balance = balance;
        }

        public int getAccountNumber() {
            return accountNumber;
        }

        public String getAccountHolder() {
            return accountHolder;
        }

        public double getBalance() {
            return balance;
        }

        public void setAccountHolder(String accountHolder) {
            this.accountHolder = accountHolder;
        }

        public synchronized void withdraw(double amount) {

            System.out.println(
                    Thread.currentThread().getName()
                            + " attempting withdrawal: ₹" + amount
            );

            if (amount <= 0) {
                System.out.println("Invalid withdrawal amount");
                return;
            }

            if (balance >= amount) {

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Transaction interrupted");
                    return;
                }

                balance -= amount;

                System.out.println(
                        Thread.currentThread().getName()
                                + " withdrawal successful: ₹" + amount
                );

                System.out.println("Remaining balance: ₹" + balance);

            } else {

                System.out.println(
                        Thread.currentThread().getName()
                                + " - Insufficient balance"
                );
            }
        }

        @Override
        public String toString() {
            return "Account Number: " + accountNumber
                    + ", Account Holder: " + accountHolder
                    + ", Balance: ₹" + balance;
        }
    }


    // ==========================================
    // PART 2: UNSAFE COUNTER
    // ==========================================

    static class UnsafeCounter {

        private int count = 0;

        public void increment() {
            count++;
        }

        public int getCount() {
            return count;
        }
    }


    // ==========================================
    // PART 3: SAFE COUNTER
    // ==========================================

    static class SafeCounter {

        private int count = 0;

        public synchronized void increment() {
            count++;
        }

        public int getCount() {
            return count;
        }
    }


    // ==========================================
    // PART 5: SYNCHRONIZED BLOCK
    // ==========================================

    static class EmployeeSalaryProcessor {

        private double salary = 30000;

        private final Object salaryLock = new Object();

        public void updateSalary(double increment) {

            System.out.println(
                    Thread.currentThread().getName()
                            + " is processing salary"
            );

            // Independent work outside synchronized block

            System.out.println("Checking employee details...");

            synchronized (salaryLock) {

                salary += increment;

                System.out.println(
                        Thread.currentThread().getName()
                                + " updated salary to: ₹" + salary
                );
            }

            System.out.println("Salary processing completed");
        }

        public double getSalary() {
            synchronized (salaryLock) {
                return salary;
            }
        }
    }


    // ==========================================
    // PART 6: CLASS-LEVEL LOCKING
    // ==========================================

    static class CompanyEmployeeCounter {

        private static int employeeCount = 0;

        public static synchronized void incrementEmployeeCount() {
            employeeCount++;
        }

        public static int getEmployeeCount() {
            return employeeCount;
        }
    }


    // ==========================================
    // BONUS: INSTANCE LOCK VS CLASS LOCK
    // ==========================================

    static class LockDemonstration {

        public synchronized void instanceMethod() {

            System.out.println(
                    Thread.currentThread().getName()
                            + " acquired INSTANCE lock"
            );

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Instance method completed");
        }

        public static synchronized void staticMethod() {

            System.out.println(
                    Thread.currentThread().getName()
                            + " acquired CLASS lock"
            );

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Static method completed");
        }
    }


    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args)
            throws InterruptedException {


        // PART 1 & 4: BANK ACCOUNT

        System.out.println("\n===== BANK ACCOUNT =====");

        Day75BankAccount account =
                new Day75BankAccount(101, "Rahul", 10000);

        System.out.println(account);

        Thread bankThread1 = new Thread(
                () -> account.withdraw(7000),
                "Bank-Thread-1"
        );

        Thread bankThread2 = new Thread(
                () -> account.withdraw(5000),
                "Bank-Thread-2"
        );

        bankThread1.start();
        bankThread2.start();

        bankThread1.join();
        bankThread2.join();

        System.out.println("Final Balance: ₹" + account.getBalance());


        // PART 2: UNSAFE COUNTER

        System.out.println("\n===== UNSAFE COUNTER =====");

        UnsafeCounter unsafeCounter = new UnsafeCounter();

        Thread unsafeThread1 = new Thread(() -> {

            for (int i = 0; i < 100000; i++) {
                unsafeCounter.increment();
            }

        });

        Thread unsafeThread2 = new Thread(() -> {

            for (int i = 0; i < 100000; i++) {
                unsafeCounter.increment();
            }

        });

        unsafeThread1.start();
        unsafeThread2.start();

        unsafeThread1.join();
        unsafeThread2.join();

        System.out.println(
                "Unsafe Counter Result: " + unsafeCounter.getCount()
        );


        // PART 3: SAFE COUNTER

        System.out.println("\n===== SAFE COUNTER =====");

        SafeCounter safeCounter = new SafeCounter();

        Thread safeThread1 = new Thread(() -> {

            for (int i = 0; i < 100000; i++) {
                safeCounter.increment();
            }

        });

        Thread safeThread2 = new Thread(() -> {

            for (int i = 0; i < 100000; i++) {
                safeCounter.increment();
            }

        });

        safeThread1.start();
        safeThread2.start();

        safeThread1.join();
        safeThread2.join();

        System.out.println(
                "Safe Counter Result: " + safeCounter.getCount()
        );


        // PART 5: SYNCHRONIZED BLOCK

        System.out.println("\n===== EMPLOYEE SALARY =====");

        EmployeeSalaryProcessor processor =
                new EmployeeSalaryProcessor();

        Thread salaryThread1 = new Thread(
                () -> processor.updateSalary(5000),
                "Salary-Thread-1"
        );

        Thread salaryThread2 = new Thread(
                () -> processor.updateSalary(7000),
                "Salary-Thread-2"
        );

        salaryThread1.start();
        salaryThread2.start();

        salaryThread1.join();
        salaryThread2.join();

        System.out.println(
                "Final Employee Salary: ₹" + processor.getSalary()
        );


        // PART 6: CLASS-LEVEL LOCKING

        System.out.println("\n===== CLASS LEVEL LOCK =====");

        Thread employeeThread1 = new Thread(() -> {

            for (int i = 0; i < 1000; i++) {
                CompanyEmployeeCounter.incrementEmployeeCount();
            }

        });

        Thread employeeThread2 = new Thread(() -> {

            for (int i = 0; i < 1000; i++) {
                CompanyEmployeeCounter.incrementEmployeeCount();
            }

        });

        employeeThread1.start();
        employeeThread2.start();

        employeeThread1.join();
        employeeThread2.join();

        System.out.println(
                "Total Employees: "
                        + CompanyEmployeeCounter.getEmployeeCount()
        );


        // BONUS: INSTANCE LOCK VS CLASS LOCK

        System.out.println("\n===== BONUS LOCK DEMONSTRATION =====");

        LockDemonstration demo = new LockDemonstration();

        Thread instanceThread = new Thread(
                () -> demo.instanceMethod(),
                "Instance-Thread"
        );

        Thread staticThread = new Thread(
                () -> LockDemonstration.staticMethod(),
                "Static-Thread"
        );

        instanceThread.start();
        staticThread.start();

        instanceThread.join();
        staticThread.join();

        System.out.println("\n===== DAY 75 COMPLETED =====");
    }
}
