
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;
import java.util.List;
import java.util.ArrayList;

// ==========================================
// PART 1: IMMUTABLE EMPLOYEE
// ==========================================

final class EmployeeClass {

    private final int id;
    private final String name;
    private final String department;

    public EmployeeClass(int id, String name, String department) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Employee ID must be positive"
            );
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Employee name cannot be empty"
            );
        }

        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Department cannot be empty"
            );
        }

        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}


// ==========================================
// PART 2: THREADLOCAL REQUEST CONTEXT
// ==========================================

class RequestContext {

    private static final ThreadLocal<String> requestId =
            new ThreadLocal<>();

    public static void setRequestId(String id) {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Request ID cannot be empty"
            );
        }

        requestId.set(id);
    }

    public static String getRequestId() {
        return requestId.get();
    }

    public static void clear() {
        requestId.remove();
    }
}


// ==========================================
// PART 3: PRODUCER-CONSUMER ORDER QUEUE
// ==========================================

class OrderQueue {

    private final BlockingQueue<String> queue =
            new ArrayBlockingQueue<>(5);

    public void submitOrder(String order) {

        if (order == null || order.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Order cannot be empty"
            );
        }

        try {
            queue.put(order);

            System.out.println(
                    Thread.currentThread().getName()
                            + " submitted: " + order
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Producer interrupted while submitting order"
            );
        }
    }

    public String processOrder() {

        try {

            String order = queue.take();

            System.out.println(
                    Thread.currentThread().getName()
                            + " processing: " + order
            );

            return order;

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Consumer interrupted while waiting for order"
            );

            return null;
        }
    }
}


// ==========================================
// PART 4: THREAD-SAFE ORDER STATISTICS
// ==========================================

class OrderStatistics {

    private final AtomicInteger totalOrders =
            new AtomicInteger(0);

    private final LongAdder totalOrderValue =
            new LongAdder();

    public void incrementOrders() {
        totalOrders.incrementAndGet();
    }

    public void addOrderValue(long value) {

        if (value < 0) {
            throw new IllegalArgumentException(
                    "Order value cannot be negative"
            );
        }

        totalOrderValue.add(value);
    }

    public int getTotalOrders() {
        return totalOrders.get();
    }

    public long getTotalOrderValue() {
        return totalOrderValue.sum();
    }
}


// ==========================================
// PART 5: ENUM SINGLETON
// ==========================================

enum ApplicationConfig {

    INSTANCE;

    private final String applicationName =
            "Concurrent Order Processing System";

    public void displayInformation() {

        System.out.println(
                "Application Name: " + applicationName
        );

        System.out.println(
                "Singleton Instance: " + this
        );
    }
}


// ==========================================
// BONUS: TASK PROCESSOR
// ==========================================

class TaskProcessor {

    public static void executeTasks() {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        List<Future<Integer>> results =
                new ArrayList<>();

        try {

            // Submit five Callable tasks

            for (int i = 1; i <= 5; i++) {

                final int orderId = i;

                Callable<Integer> task = () -> {

                    System.out.println(
                            Thread.currentThread().getName()
                                    + " processing bonus order: "
                                    + orderId
                    );

                    Thread.sleep(500);

                    return orderId;
                };

                results.add(executor.submit(task));
            }

            // Collect Future results

            for (Future<Integer> future : results) {

                try {

                    Integer processedOrderId = future.get();

                    System.out.println(
                            "Bonus processed order ID: "
                                    + processedOrderId
                    );

                } catch (Exception e) {

                    System.err.println(
                            "Task execution failed: "
                                    + e.getMessage()
                    );
                }
            }

        } finally {

            executor.shutdown();

            try {

                if (!executor.awaitTermination(
                        10, TimeUnit.SECONDS)) {

                    executor.shutdownNow();

                    if (!executor.awaitTermination(
                            10, TimeUnit.SECONDS)) {

                        System.err.println(
                                "Executor did not terminate"
                        );
                    }
                }

            } catch (InterruptedException e) {

                executor.shutdownNow();

                Thread.currentThread().interrupt();
            }
        }
    }
}


// ==========================================
// PART 6: MAIN INTEGRATION
// ==========================================

public class Day82 {

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println(
                "===================================="
        );

        System.out.println(
                "DAY 82 - CONCURRENT ORDER PROCESSING"
        );

        System.out.println(
                "===================================="
        );


        // ----------------------------------
        // PART 1: EMPLOYEE OBJECTS
        // ----------------------------------

        System.out.println("\n1. EMPLOYEE DETAILS");

        EmployeeClass emp1 = new EmployeeClass(
                101, "John", "IT"
        );

        EmployeeClass emp2 = new EmployeeClass(
                102, "David", "Finance"
        );

        System.out.println(emp1);
        System.out.println(emp2);


        // ----------------------------------
        // PART 2: THREADLOCAL DEMONSTRATION
        // ----------------------------------

        System.out.println("\n2. THREADLOCAL REQUEST CONTEXT");

        Runnable request1 = () -> {

            try {

                RequestContext.setRequestId("REQ-101");

                System.out.println(
                        Thread.currentThread().getName()
                                + " Request ID: "
                                + RequestContext.getRequestId()
                );

            } finally {

                RequestContext.clear();
            }
        };

        Runnable request2 = () -> {

            try {

                RequestContext.setRequestId("REQ-202");

                System.out.println(
                        Thread.currentThread().getName()
                                + " Request ID: "
                                + RequestContext.getRequestId()
                );

            } finally {

                RequestContext.clear();
            }
        };

        Thread requestThread1 =
                new Thread(request1, "Request-Thread-1");

        Thread requestThread2 =
                new Thread(request2, "Request-Thread-2");

        requestThread1.start();
        requestThread2.start();

        requestThread1.join();
        requestThread2.join();


        // ----------------------------------
        // PART 3: PRODUCER-CONSUMER
        // ----------------------------------

        System.out.println("\n3. PRODUCER-CONSUMER QUEUE");

        OrderQueue orderQueue = new OrderQueue();

        final int totalOrders = 10;
        final int totalProducers = 2;
        final int totalConsumers = 2;

        // Poison pills signal that production is complete.
        // Each consumer receives one poison pill.

        final String POISON_PILL = "__STOP__";

        Thread producer1 = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {

                orderQueue.submitOrder("ORDER-" + i);
            }

        }, "Producer-1");


        Thread producer2 = new Thread(() -> {

            for (int i = 6; i <= 10; i++) {

                orderQueue.submitOrder("ORDER-" + i);
            }

        }, "Producer-2");


        Runnable consumerTask = () -> {

            while (!Thread.currentThread().isInterrupted()) {

                String order = orderQueue.processOrder();

                if (order == null) {
                    break;
                }

                if (POISON_PILL.equals(order)) {
                    break;
                }

                System.out.println(
                        Thread.currentThread().getName()
                                + " completed: " + order
                );
            }
        };


        Thread consumer1 =
                new Thread(consumerTask, "Consumer-1");

        Thread consumer2 =
                new Thread(consumerTask, "Consumer-2");


        // Start consumers before producers

        consumer1.start();
        consumer2.start();

        producer1.start();
        producer2.start();


        // Wait for producers to finish

        producer1.join();
        producer2.join();


        // Send poison pills after all orders are submitted

        orderQueue.submitOrder(POISON_PILL);
        orderQueue.submitOrder(POISON_PILL);


        // Wait for consumers to finish

        consumer1.join();
        consumer2.join();


        // ----------------------------------
        // PART 4: ORDER STATISTICS
        // ----------------------------------

        System.out.println("\n4. THREAD-SAFE ORDER STATISTICS");

        OrderStatistics statistics =
                new OrderStatistics();

        int numberOfWorkers = 5;
        int ordersPerWorker = 100;

        Thread[] workers =
                new Thread[numberOfWorkers];

        for (int i = 0; i < numberOfWorkers; i++) {

            workers[i] = new Thread(() -> {

                for (int j = 0; j < ordersPerWorker; j++) {

                    statistics.incrementOrders();

                    statistics.addOrderValue(100);
                }

            }, "Statistics-Worker-" + (i + 1));

            workers[i].start();
        }


        // Wait for all statistics workers

        for (Thread worker : workers) {
            worker.join();
        }


        System.out.println(
                "Total Processed Orders: "
                        + statistics.getTotalOrders()
        );

        System.out.println(
                "Total Order Value: "
                        + statistics.getTotalOrderValue()
        );


        // ----------------------------------
        // PART 5: ENUM SINGLETON
        // ----------------------------------

        System.out.println("\n5. ENUM SINGLETON");

        Runnable singletonTask = () -> {

            ApplicationConfig config =
                    ApplicationConfig.INSTANCE;

            System.out.println(
                    Thread.currentThread().getName()
                            + " Instance: "
                            + System.identityHashCode(config)
            );

            config.displayInformation();
        };


        Thread singletonThread1 =
                new Thread(singletonTask, "Singleton-Thread-1");

        Thread singletonThread2 =
                new Thread(singletonTask, "Singleton-Thread-2");

        singletonThread1.start();
        singletonThread2.start();

        singletonThread1.join();
        singletonThread2.join();


        // ----------------------------------
        // BONUS: EXECUTOR SERVICE
        // ----------------------------------

        System.out.println("\n6. BONUS TASK PROCESSOR");

        TaskProcessor.executeTasks();


        // ----------------------------------
        // FINAL SUMMARY
        // ----------------------------------

        System.out.println("\n====================================");

        System.out.println(
                "DAY 82 EXECUTION COMPLETED"
        );

        System.out.println(
                "====================================");

        System.out.println(
                "Employee Objects Created: 2"
        );

        System.out.println(
                "Request Threads Executed: 2"
        );

        System.out.println(
                "Orders Submitted: " + totalOrders
        );

        System.out.println(
                "Producers: " + totalProducers
        );

        System.out.println(
                "Consumers: " + totalConsumers
        );

        System.out.println(
                "Statistics Workers: " + numberOfWorkers
        );

        System.out.println(
                "Statistics Orders: "
                        + statistics.getTotalOrders()
        );

        System.out.println(
                "Statistics Order Value: "
                        + statistics.getTotalOrderValue()
        );

        System.out.println(
                "Bonus Tasks Submitted: 5"
        );

        System.out.println(
                "All worker threads completed successfully."
        );

        System.out.println(
                "====================================");
    }
}
