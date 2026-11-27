
public class Day76 {

    // ==========================================
    // PART 1: DEADLOCK DEMONSTRATION
    // ==========================================

    static class DeadlockDemo {

        private final Object lockA = new Object();
        private final Object lockB = new Object();

        public void startDemo() {

            Thread t1 = new Thread(() -> {

                synchronized (lockA) {
                    System.out.println("Thread 1 acquired Lock A");

                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }

                    System.out.println("Thread 1 waiting for Lock B");

                    synchronized (lockB) {
                        System.out.println("Thread 1 acquired Lock B");
                    }
                }

            }, "Thread-1");

            Thread t2 = new Thread(() -> {

                synchronized (lockB) {
                    System.out.println("Thread 2 acquired Lock B");

                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }

                    System.out.println("Thread 2 waiting for Lock A");

                    synchronized (lockA) {
                        System.out.println("Thread 2 acquired Lock A");
                    }
                }

            }, "Thread-2");

            // Daemon threads prevent a deadlock from
            // keeping the JVM alive indefinitely.
            t1.setDaemon(true);
            t2.setDaemon(true);

            t1.start();
            t2.start();
        }
    }


    // ==========================================
    // PART 2: DEADLOCK PREVENTION
    // ==========================================

    static class DeadlockPrevention {

        private final Object lockA = new Object();
        private final Object lockB = new Object();

        public void startDemo() throws InterruptedException {

            Runnable task = () -> {

                synchronized (lockA) {

                    System.out.println(
                            Thread.currentThread().getName()
                                    + " acquired Lock A");

                    synchronized (lockB) {

                        System.out.println(
                                Thread.currentThread().getName()
                                        + " acquired Lock B");

                        System.out.println(
                                Thread.currentThread().getName()
                                        + " completed successfully");
                    }
                }
            };

            Thread t1 = new Thread(task, "Prevention-1");
            Thread t2 = new Thread(task, "Prevention-2");

            t1.start();
            t2.start();

            t1.join();
            t2.join();

            System.out.println("Both threads completed.");
        }
    }


    // ==========================================
    // PART 3 & PART 4: SHARED STORAGE
    // ==========================================

    static class SharedStorage {

        private int item;
        private boolean available = false;

        // Producer
        public synchronized void produce(int value)
                throws InterruptedException {

            while (available) {

                System.out.println(
                        Thread.currentThread().getName()
                                + " waiting: Storage is full");

                wait();
            }

            item = value;
            available = true;

            System.out.println(
                    Thread.currentThread().getName()
                            + " Produced: " + item);

            notifyAll();
        }

        // Consumer required for Part 3
        public synchronized void consume()
                throws InterruptedException {

            int consumedItem = consumeItem();

            System.out.println(
                    Thread.currentThread().getName()
                            + " Consumed: " + consumedItem);
        }

        // Consumer used by Part 4 to track consumed items
        public synchronized int consumeItem()
                throws InterruptedException {

            while (!available) {

                System.out.println(
                        Thread.currentThread().getName()
                                + " waiting: Storage is empty");

                wait();
            }

            int consumedItem = item;
            available = false;

            System.out.println(
                    Thread.currentThread().getName()
                            + " Consumed: " + consumedItem);

            notifyAll();

            return consumedItem;
        }
    }


    // ==========================================
    // PART 3: ONE PRODUCER AND ONE CONSUMER
    // ==========================================

    static void producerConsumerDemo()
            throws InterruptedException {

        System.out.println("\n===== PART 3 =====");

        SharedStorage storage = new SharedStorage();

        Thread producer = new Thread(() -> {

            try {
                for (int i = 1; i <= 5; i++) {
                    storage.produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Producer interrupted");
            }

        }, "Producer");

        Thread consumer = new Thread(() -> {

            try {
                for (int i = 1; i <= 5; i++) {
                    storage.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer interrupted");
            }

        }, "Consumer");

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        System.out.println("Part 3 completed.");
    }


    // ==========================================
    // PART 4: MULTIPLE PRODUCERS AND CONSUMERS
    // ==========================================

    static void multipleProducerConsumerDemo()
            throws InterruptedException {

        System.out.println("\n===== PART 4 =====");

        SharedStorage storage = new SharedStorage();

        // Two producers
        Thread producer1 = new Thread(() -> {

            try {
                for (int i = 1; i <= 5; i++) {
                    storage.produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }, "Producer-1");


        Thread producer2 = new Thread(() -> {

            try {
                for (int i = 6; i <= 10; i++) {
                    storage.produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }, "Producer-2");


        // Two consumers
        Thread consumer1 = new Thread(() -> {

            try {
                for (int i = 1; i <= 5; i++) {
                    storage.consumeItem();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }, "Consumer-1");


        Thread consumer2 = new Thread(() -> {

            try {
                for (int i = 1; i <= 5; i++) {
                    storage.consumeItem();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }, "Consumer-2");


        // Start all threads
        producer1.start();
        producer2.start();

        consumer1.start();
        consumer2.start();


        // Wait for all threads to finish
        producer1.join();
        producer2.join();

        consumer1.join();
        consumer2.join();

        System.out.println("\nPart 4 completed.");
        System.out.println("Total items produced: 10");
        System.out.println("Total items consumed: 10");
    }


    // ==========================================
    // PART 5: WAITING THREAD AND INTERRUPTION
    // ==========================================

    static void waitingThreadDemo()
            throws InterruptedException {

        System.out.println("\n===== PART 5 =====");

        Object lock = new Object();

        boolean[] notified = {false};


        // Waiting thread
        Thread waitingThread = new Thread(() -> {

            synchronized (lock) {

                try {

                    System.out.println(
                            "Waiting thread acquired monitor");

                    while (!notified[0]) {

                        System.out.println(
                                "Waiting thread calling wait()");

                        lock.wait();
                    }

                    System.out.println(
                            "Waiting thread reacquired monitor");

                    System.out.println(
                            "Waiting thread resumed successfully");

                } catch (InterruptedException e) {

                    System.out.println(
                            "Waiting thread was interrupted");

                    Thread.currentThread().interrupt();
                }
            }

        }, "Waiting-Thread");


        // Notifying thread
        Thread notifyingThread = new Thread(() -> {

            synchronized (lock) {

                System.out.println(
                        "Notifying thread acquired monitor");

                notified[0] = true;

                lock.notifyAll();

                System.out.println(
                        "Notification sent");

                try {

                    // Demonstrates that the waiting thread
                    // cannot reacquire the monitor yet.
                    Thread.sleep(2000);

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                System.out.println(
                        "Notifying thread releasing monitor");
            }

        }, "Notifying-Thread");


        waitingThread.start();

        // Give the waiting thread time to enter wait()
        Thread.sleep(500);

        notifyingThread.start();

        waitingThread.join();
        notifyingThread.join();


        // Separate interruption demonstration
        System.out.println("\n--- Interruption Example ---");

        Object interruptLock = new Object();

        Thread interruptThread = new Thread(() -> {

            synchronized (interruptLock) {

                try {

                    System.out.println(
                            "Interrupt thread is waiting");

                    interruptLock.wait();

                } catch (InterruptedException e) {

                    System.out.println(
                            "InterruptedException caught!");

                    Thread.currentThread().interrupt();
                }
            }

        }, "Interrupt-Thread");


        interruptThread.start();

        Thread.sleep(500);

        System.out.println("Main thread interrupting worker");

        interruptThread.interrupt();

        interruptThread.join();

        System.out.println("Part 5 completed.");
    }


    // ==========================================
    // BONUS: EXPLANATION
    // ==========================================

    static void bonusExplanation() {

        System.out.println("\n===== BONUS =====");

        System.out.println(
                "1. notify() wakes only one waiting thread.");

        System.out.println(
                "2. It may wake a producer when storage is full, "
                        + "or a consumer when storage is empty.");

        System.out.println(
                "3. The awakened thread may not be able to proceed.");

        System.out.println(
                "4. notifyAll() wakes all waiting threads, "
                        + "allowing them to recheck their conditions.");

        System.out.println(
                "5. while is essential because of spurious wakeups "
                        + "and changing shared conditions.");
    }


    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("===== DAY 76 ASSIGNMENT =====");


        // Part 1
        System.out.println("\n===== PART 1 =====");

        DeadlockDemo deadlock = new DeadlockDemo();
        deadlock.startDemo();


        // Part 2
        System.out.println("\n===== PART 2 =====");

        DeadlockPrevention prevention =
                new DeadlockPrevention();

        prevention.startDemo();


        // Part 3
        producerConsumerDemo();


        // Part 4
        multipleProducerConsumerDemo();


        // Part 5
        waitingThreadDemo();


        // Bonus
        bonusExplanation();


        System.out.println("\n===== DAY 76 COMPLETED =====");
    }
}
