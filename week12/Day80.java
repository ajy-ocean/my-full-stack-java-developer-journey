
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public class Day80 {

    // ==========================================
    // PART 1: AtomicInteger Counter
    // ==========================================

    static class AtomicCounter {

        private AtomicInteger count = new AtomicInteger(0);

        public int increment() {
            return count.incrementAndGet();
        }

        public int decrement() {
            return count.decrementAndGet();
        }

        public int add(int value) {
            return count.addAndGet(value);
        }

        public int getCount() {
            return count.get();
        }

        public boolean resetIfExpected(int expected, int newValue) {
            return count.compareAndSet(expected, newValue);
        }
    }

    // ==========================================
    // PART 3: AtomicLong Transaction Counter
    // ==========================================

    static class AtomicLongCounter {

        private AtomicLong transactionCount = new AtomicLong(0);

        public long recordTransaction() {
            return transactionCount.incrementAndGet();
        }

        public long recordTransactions(long amount) {
            return transactionCount.addAndGet(amount);
        }

        public long getTotalTransactions() {
            return transactionCount.get();
        }
    }

    // ==========================================
    // PART 4: AtomicReference Order Status Manager
    // ==========================================

    static class OrderStatusManager {

        private AtomicReference<String> status =
                new AtomicReference<>("CREATED");

        public String getStatus() {
            return status.get();
        }

        public boolean confirmOrder() {
            return status.compareAndSet("CREATED", "CONFIRMED");
        }

        public boolean shipOrder() {
            return status.compareAndSet("CONFIRMED", "SHIPPED");
        }

        public boolean deliverOrder() {
            return status.compareAndSet("SHIPPED", "DELIVERED");
        }

        public boolean cancelOrder() {

            while (true) {

                String currentStatus = status.get();

                if (currentStatus.equals("CREATED") ||
                        currentStatus.equals("CONFIRMED")) {

                    if (status.compareAndSet(currentStatus, "CANCELLED")) {
                        return true;
                    }

                } else {
                    return false;
                }
            }
        }
    }

    // ==========================================
    // PART 5: LongAdder Request Statistics
    // ==========================================

    static class RequestStatistics {

        private LongAdder totalRequests = new LongAdder();
        private LongAdder successfulRequests = new LongAdder();
        private LongAdder failedRequests = new LongAdder();

        public void recordSuccess() {
            successfulRequests.increment();
            totalRequests.increment();
        }

        public void recordFailure() {
            failedRequests.increment();
            totalRequests.increment();
        }

        public long getTotalRequests() {
            return totalRequests.sum();
        }

        public long getSuccessfulRequests() {
            return successfulRequests.sum();
        }

        public long getFailedRequests() {
            return failedRequests.sum();
        }

        public void printStatistics() {

            System.out.println("Total Requests: " + getTotalRequests());

            System.out.println("Successful Requests: "
                    + getSuccessfulRequests());

            System.out.println("Failed Requests: "
                    + getFailedRequests());
        }
    }

    // ==========================================
    // PART 6: Synchronized Counter
    // ==========================================

    static class SynchronizedCounter {

        private int count = 0;

        public synchronized void increment() {
            count++;
        }

        public synchronized int getCount() {
            return count;
        }
    }

    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args) throws InterruptedException {

        // ======================================
        // PART 1: AtomicInteger Basic Testing
        // ======================================

        System.out.println("========== PART 1 ==========");

        AtomicCounter counter = new AtomicCounter();

        System.out.println(counter.increment());
        System.out.println(counter.increment());
        System.out.println(counter.add(10));
        System.out.println(counter.decrement());
        System.out.println(counter.getCount());

        System.out.println(counter.resetIfExpected(12, 0));
        System.out.println(counter.getCount());

        System.out.println(counter.resetIfExpected(11, 0));
        System.out.println(counter.getCount());


        // ======================================
        // PART 2: Concurrent AtomicInteger Updates
        // ======================================

        System.out.println("\n========== PART 2 ==========");

        AtomicCounter concurrentCounter = new AtomicCounter();

        int numberOfThreads = 10;
        int incrementsPerThread = 10000;

        Thread[] threads = new Thread[numberOfThreads];

        for (int i = 0; i < numberOfThreads; i++) {

            threads[i] = new Thread(() -> {

                for (int j = 0; j < incrementsPerThread; j++) {
                    concurrentCounter.increment();
                }

            });

            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        int expectedCount = numberOfThreads * incrementsPerThread;
        int actualCount = concurrentCounter.getCount();

        System.out.println("Expected count: " + expectedCount);
        System.out.println("Actual count: " + actualCount);

        System.out.println("Counter verification: "
                + (expectedCount == actualCount ? "PASSED" : "FAILED"));


        // ======================================
        // PART 3: AtomicLong Transaction Counter
        // ======================================

        System.out.println("\n========== PART 3 ==========");

        AtomicLongCounter transactions = new AtomicLongCounter();

        System.out.println(transactions.recordTransaction());
        System.out.println(transactions.recordTransaction());
        System.out.println(transactions.recordTransactions(100));
        System.out.println(transactions.getTotalTransactions());

        Thread[] transactionThreads = new Thread[5];

        for (int i = 0; i < 5; i++) {

            transactionThreads[i] = new Thread(() -> {

                for (int j = 0; j < 2000; j++) {
                    transactions.recordTransaction();
                }

            });

            transactionThreads[i].start();
        }

        for (Thread thread : transactionThreads) {
            thread.join();
        }

        long expectedTransactions = 10102;
        long actualTransactions = transactions.getTotalTransactions();

        System.out.println("Expected transactions: "
                + expectedTransactions);

        System.out.println("Actual transactions: "
                + actualTransactions);


        // ======================================
        // PART 4: AtomicReference Order Manager
        // ======================================

        System.out.println("\n========== PART 4 ==========");

        OrderStatusManager order = new OrderStatusManager();

        System.out.println(order.getStatus());
        System.out.println(order.confirmOrder());
        System.out.println(order.getStatus());
        System.out.println(order.shipOrder());
        System.out.println(order.deliverOrder());
        System.out.println(order.getStatus());
        System.out.println(order.cancelOrder());


        // ======================================
        // PART 5: LongAdder Request Statistics
        // ======================================

        System.out.println("\n========== PART 5 ==========");

        RequestStatistics statistics = new RequestStatistics();

        Thread[] requestThreads = new Thread[10];

        for (int i = 0; i < 10; i++) {

            requestThreads[i] = new Thread(() -> {

                for (int j = 0; j < 800; j++) {
                    statistics.recordSuccess();
                }

                for (int j = 0; j < 200; j++) {
                    statistics.recordFailure();
                }

            });

            requestThreads[i].start();
        }

        for (Thread thread : requestThreads) {
            thread.join();
        }

        statistics.printStatistics();


        // ======================================
        // PART 6: Counter Comparison
        // ======================================

        System.out.println("\n========== PART 6 ==========");

        int comparisonThreads = 10;
        int comparisonIncrements = 100000;

        // 1. SynchronizedCounter

        SynchronizedCounter syncCounter = new SynchronizedCounter();

        Thread[] syncThreads = new Thread[comparisonThreads];

        for (int i = 0; i < comparisonThreads; i++) {

            syncThreads[i] = new Thread(() -> {

                for (int j = 0; j < comparisonIncrements; j++) {
                    syncCounter.increment();
                }

            });

            syncThreads[i].start();
        }

        for (Thread thread : syncThreads) {
            thread.join();
        }

        System.out.println("Synchronized Counter: "
                + syncCounter.getCount());


        // 2. AtomicInteger Counter

        AtomicCounter atomicCounter = new AtomicCounter();

        Thread[] atomicThreads = new Thread[comparisonThreads];

        for (int i = 0; i < comparisonThreads; i++) {

            atomicThreads[i] = new Thread(() -> {

                for (int j = 0; j < comparisonIncrements; j++) {
                    atomicCounter.increment();
                }

            });

            atomicThreads[i].start();
        }

        for (Thread thread : atomicThreads) {
            thread.join();
        }

        System.out.println("AtomicInteger Counter: "
                + atomicCounter.getCount());


        // 3. LongAdder Counter

        LongAdder longAdder = new LongAdder();

        Thread[] adderThreads = new Thread[comparisonThreads];

        for (int i = 0; i < comparisonThreads; i++) {

            adderThreads[i] = new Thread(() -> {

                for (int j = 0; j < comparisonIncrements; j++) {
                    longAdder.increment();
                }

            });

            adderThreads[i].start();
        }

        for (Thread thread : adderThreads) {
            thread.join();
        }

        System.out.println("LongAdder Counter: "
                + longAdder.sum());


        // ======================================
        // BONUS: CAS Stock Competition
        // ======================================

        System.out.println("\n========== BONUS CHALLENGE ==========");

        AtomicInteger stock = new AtomicInteger(100);
        AtomicInteger successfulPurchases = new AtomicInteger(0);

        int initialStock = 100;
        int customers = 10;
        int purchaseLimit = 15;

        Thread[] customerThreads = new Thread[customers];

        for (int i = 0; i < customers; i++) {

            customerThreads[i] = new Thread(() -> {

                for (int j = 0; j < purchaseLimit; j++) {

                    while (true) {

                        int currentStock = stock.get();

                        if (currentStock <= 0) {
                            break;
                        }

                        if (stock.compareAndSet(
                                currentStock,
                                currentStock - 1)) {

                            successfulPurchases.incrementAndGet();
                            break;
                        }
                    }
                }
            });

            customerThreads[i].start();
        }

        for (Thread thread : customerThreads) {
            thread.join();
        }

        int remainingStock = stock.get();
        int purchased = successfulPurchases.get();

        System.out.println("Initial Stock: " + initialStock);

        System.out.println("Successful Purchases: " + purchased);

        System.out.println("Remaining Stock: " + remainingStock);

        System.out.println("Stock Verification: "
                + (purchased == initialStock &&
                remainingStock == 0 &&
                remainingStock >= 0
                ? "PASSED" : "FAILED"));

        System.out.println("\n========== PROGRAM COMPLETED ==========");
    }
}
