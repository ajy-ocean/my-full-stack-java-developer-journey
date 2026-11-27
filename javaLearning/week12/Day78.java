
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public class Day78 {

    // =====================================================
    // PART 1: FIXED THREAD POOL
    // =====================================================

    static class Day78EmployeeTask {

        public void processEmployee(int employeeId) {

            System.out.println(
                    "Processing Employee: " + employeeId
            );

            System.out.println(
                    "Worker Thread: " +
                            Thread.currentThread().getName()
            );

            try {
                Thread.sleep(1000);

            } catch (InterruptedException e) {

                System.out.println(
                        "Employee processing interrupted: " +
                                employeeId
                );

                Thread.currentThread().interrupt();
            }
        }

        public void executeEmployeeTasks() {

            ExecutorService executor =
                    Executors.newFixedThreadPool(3);

            try {

                for (int i = 101; i <= 105; i++) {

                    final int employeeId = i;

                    executor.execute(() -> {
                        processEmployee(employeeId);
                    });
                }

            } finally {

                executor.shutdown();
            }
        }
    }


    // =====================================================
    // PART 2: SINGLE THREAD EXECUTOR
    // =====================================================

    static class Day78SequentialProcessor {

        public void executeSequentialTasks() {

            ExecutorService executor =
                    Executors.newSingleThreadExecutor();

            try {

                for (int i = 1; i <= 5; i++) {

                    final int taskNumber = i;

                    executor.execute(() -> {

                        System.out.println(
                                "Task Number: " + taskNumber
                        );

                        System.out.println(
                                "Thread Name: " +
                                        Thread.currentThread().getName()
                        );

                        try {
                            Thread.sleep(500);

                        } catch (InterruptedException e) {

                            System.out.println(
                                    "Task interrupted: " + taskNumber
                            );

                            Thread.currentThread().interrupt();
                        }
                    });
                }

            } finally {

                executor.shutdown();
            }
        }
    }


    // =====================================================
    // PART 3: RUNNABLE WITH execute() AND submit()
    // =====================================================

    static class Day78RunnableDemo {

        public void executeRunnableTasks() {

            ExecutorService executor =
                    Executors.newFixedThreadPool(2);

            try {

                Runnable task = () -> {

                    System.out.println(
                            "Runnable task is executing"
                    );

                    System.out.println(
                            "Thread Name: " +
                                    Thread.currentThread().getName()
                    );
                };

                // Using execute()
                executor.execute(task);

                // Using submit()
                Future<?> future = executor.submit(task);

                System.out.println(
                        "Future completed initially: " +
                                future.isDone()
                );

                try {

                    // Wait for submitted Runnable to complete
                    Object result = future.get();

                    System.out.println(
                            "Future result: " + result
                    );

                    System.out.println(
                            "Future completed finally: " +
                                    future.isDone()
                    );

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    System.out.println(
                            "Main thread interrupted"
                    );

                } catch (ExecutionException e) {

                    System.out.println(
                            "Task failed: " + e.getCause()
                    );
                }

            } finally {

                executor.shutdown();
            }
        }
    }


    // =====================================================
    // PART 4: CALLABLE AND FUTURE - SALARY CALCULATOR
    // =====================================================

    static class Day78SalaryCalculator {

        public void calculateSalaries() {

            ExecutorService executor =
                    Executors.newFixedThreadPool(3);

            try {

                double[] monthlySalaries = {
                        30000,
                        45000,
                        50000
                };

                int[] employeeIds = {
                        101,
                        102,
                        103
                };

                for (int i = 0; i < employeeIds.length; i++) {

                    final int employeeId = employeeIds[i];

                    final double monthlySalary =
                            monthlySalaries[i];

                    Callable<Double> salaryTask = () -> {

                        System.out.println(
                                "Calculating salary for Employee " +
                                        employeeId
                        );

                        System.out.println(
                                "Thread: " +
                                        Thread.currentThread().getName()
                        );

                        return monthlySalary * 12;
                    };

                    Future<Double> future =
                            executor.submit(salaryTask);

                    try {

                        Double annualSalary = future.get();

                        System.out.println(
                                "Employee ID: " + employeeId
                        );

                        System.out.println(
                                "Monthly Salary: " + monthlySalary
                        );

                        System.out.println(
                                "Annual Salary: " + annualSalary
                        );

                        System.out.println(
                                "----------------------------"
                        );

                    } catch (InterruptedException e) {

                        Thread.currentThread().interrupt();

                        System.out.println(
                                "Salary calculation interrupted"
                        );

                        break;

                    } catch (ExecutionException e) {

                        System.out.println(
                                "Salary calculation failed: " +
                                        e.getCause()
                        );
                    }
                }

            } finally {

                executor.shutdown();
            }
        }
    }


    // =====================================================
    // PART 5: FUTURE METHODS AND EXCEPTION HANDLING
    // =====================================================

    static class Day78FutureDemo {

        public void demonstrateFuture() {

            ExecutorService executor =
                    Executors.newFixedThreadPool(2);

            try {

                // Task 1: Successful Callable

                Callable<String> task = () -> {

                    System.out.println(
                            "Long-running task started"
                    );

                    Thread.sleep(3000);

                    return "Task completed successfully!";
                };

                Future<String> future =
                        executor.submit(task);

                // Wait briefly while the task is still incomplete.
                // The task itself requires 3 seconds of sleep.

                try {

                    Thread.sleep(200);

                    System.out.println(
                            "Is task completed? " +
                                    future.isDone()
                    );

                    // get() blocks until the task completes
                    String result = future.get();

                    System.out.println(
                            "Future Result: " + result
                    );

                    System.out.println(
                            "Is task completed now? " +
                                    future.isDone()
                    );

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    System.out.println(
                            "Future operation interrupted"
                    );

                } catch (ExecutionException e) {

                    System.out.println(
                            "Task failed: " + e.getCause()
                    );
                }


                // Task 2: Callable that throws an exception

                Callable<String> failedTask = () -> {

                    throw new IllegalArgumentException(
                            "Invalid employee salary"
                    );
                };

                Future<String> failedFuture =
                        executor.submit(failedTask);

                try {

                    String result = failedFuture.get();

                    System.out.println(result);

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    System.out.println(
                            "Exception task interrupted"
                    );

                } catch (ExecutionException e) {

                    System.out.println(
                            "Task execution failed!"
                    );

                    System.out.println(
                            "Underlying cause: " +
                                    e.getCause()
                    );
                }

            } finally {

                executor.shutdown();
            }
        }
    }


    // =====================================================
    // PART 6: EXECUTOR SHUTDOWN MANAGEMENT
    // =====================================================

    static class Day78ExecutorShutdown {

        public void demonstrateShutdown() {

            ExecutorService executor =
                    Executors.newFixedThreadPool(2);

            try {

                // Submit four tasks

                for (int i = 1; i <= 4; i++) {

                    final int taskNumber = i;

                    executor.execute(() -> {

                        System.out.println(
                                "Executing shutdown task: " +
                                        taskNumber
                        );

                        System.out.println(
                                "Thread: " +
                                        Thread.currentThread().getName()
                        );

                        try {

                            Thread.sleep(1000);

                        } catch (InterruptedException e) {

                            System.out.println(
                                    "Task interrupted: " +
                                            taskNumber
                            );

                            Thread.currentThread().interrupt();
                        }
                    });
                }

                // Stop accepting new tasks
                executor.shutdown();

                System.out.println(
                        "Executor shutdown initiated"
                );

                // Wait for submitted tasks to finish
                boolean completed =
                        executor.awaitTermination(
                                10,
                                TimeUnit.SECONDS
                        );

                if (completed) {

                    System.out.println(
                            "All tasks completed normally"
                    );

                } else {

                    System.out.println(
                            "Timeout! Forcing shutdown..."
                    );

                    executor.shutdownNow();
                }

            } catch (InterruptedException e) {

                System.out.println(
                        "Shutdown waiting interrupted"
                );

                executor.shutdownNow();

                // Restore interrupt status
                Thread.currentThread().interrupt();
            }
        }
    }


    // =====================================================
    // MAIN METHOD
    // =====================================================

    public static void main(String[] args) {

        System.out.println(
                "\n========== DAY 78 =========="
        );


        // PART 1

        System.out.println(
                "\n===== PART 1: FIXED THREAD POOL ====="
        );

        Day78EmployeeTask employeeTask =
                new Day78EmployeeTask();

        employeeTask.executeEmployeeTasks();


        // PART 2

        System.out.println(
                "\n===== PART 2: SINGLE THREAD EXECUTOR ====="
        );

        Day78SequentialProcessor sequentialProcessor =
                new Day78SequentialProcessor();

        sequentialProcessor.executeSequentialTasks();


        // PART 3

        System.out.println(
                "\n===== PART 3: RUNNABLE AND FUTURE ====="
        );

        Day78RunnableDemo runnableDemo =
                new Day78RunnableDemo();

        runnableDemo.executeRunnableTasks();


        // PART 4

        System.out.println(
                "\n===== PART 4: CALLABLE AND SALARY ====="
        );

        Day78SalaryCalculator salaryCalculator =
                new Day78SalaryCalculator();

        salaryCalculator.calculateSalaries();


        // PART 5

        System.out.println(
                "\n===== PART 5: FUTURE DEMO ====="
        );

        Day78FutureDemo futureDemo =
                new Day78FutureDemo();

        futureDemo.demonstrateFuture();


        // PART 6

        System.out.println(
                "\n===== PART 6: EXECUTOR SHUTDOWN ====="
        );

        Day78ExecutorShutdown shutdownDemo =
                new Day78ExecutorShutdown();

        shutdownDemo.demonstrateShutdown();


        System.out.println(
                "\n========== DAY 78 COMPLETED =========="
        );
    }
}
