
package utility;

import model.Employee;

import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class EmployeeStatistics {

    private final AtomicInteger processedCount =
            new AtomicInteger(0);

    public void processEmployees(List<Employee> employees)
            throws InterruptedException {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        try {

            for (Employee employee : employees) {

                executor.submit(() -> {

                    try {

                        // Simulate employee processing
                        System.out.println(
                                Thread.currentThread().getName()
                                        + " processing employee: "
                                        + employee.getName());

                        // Increment only after successful processing
                        processedCount.incrementAndGet();

                    } catch (RuntimeException exception) {

                        System.err.println(
                                "Processing failed for employee "
                                        + employee.getId() + ": "
                                        + exception.getMessage());
                    }
                });
            }

        } finally {

            executor.shutdown();

            try {

                if (!executor.awaitTermination(
                        30, TimeUnit.SECONDS)) {

                    executor.shutdownNow();

                    if (!executor.awaitTermination(
                            30, TimeUnit.SECONDS)) {

                        System.err.println(
                                "Executor did not terminate.");
                    }
                }

            } catch (InterruptedException exception) {

                executor.shutdownNow();

                Thread.currentThread().interrupt();

                throw exception;
            }
        }

        System.out.println(
                "\nSuccessfully processed employees: "
                        + processedCount.get());
    }

    public int getProcessedCount() {
        return processedCount.get();
    }
}
