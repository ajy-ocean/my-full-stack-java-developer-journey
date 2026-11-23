
public class Day77 {

    // ==========================================
    // PART 1 - VOLATILE SHUTDOWN FLAG
    // ==========================================

    static class Day77TaskManager {

        private volatile boolean running = true;

        public void executeTask() {

            Thread worker = new Thread(() -> {

                System.out.println("Worker started");

                while (running) {

                    System.out.println("Worker is processing...");

                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                System.out.println("Worker detected shutdown");
                System.out.println("Worker terminated");
            });

            worker.start();

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            stopTask();

            try {
                worker.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        public void stopTask() {

            System.out.println("Main thread requested shutdown");
            running = false;
        }
    }


    // ==========================================
    // PART 2 - SHARED DATA VISIBILITY
    // ==========================================

    static class Day77SharedData {

        private int data = 0;
        private volatile boolean ready = false;

        public void demonstrateVisibility() {

            Thread writer = new Thread(() -> {

                data = 100;

                System.out.println("Writer updated data");

                ready = true;
            });

            Thread reader = new Thread(() -> {

                while (!ready) {
                    // Wait until writer publishes the data
                }

                System.out.println("Reader observed ready = true");
                System.out.println("Reader read data: " + data);
            });

            reader.start();
            writer.start();

            try {
                writer.join();
                reader.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }


    // ==========================================
    // PART 3 - VOLATILE IS NOT ATOMIC
    // ==========================================

    static class Day77VolatileCounter {

        private volatile int count = 0;

        public void increment() {
            count++;
        }

        public void demonstrateCounter() {

            Runnable task = () -> {

                for (int i = 0; i < 100000; i++) {
                    increment();
                }
            };

            Thread t1 = new Thread(task);
            Thread t2 = new Thread(task);

            t1.start();
            t2.start();

            try {
                t1.join();
                t2.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            System.out.println("Volatile counter result: " + count);
            System.out.println("Expected counter result: 200000");
        }
    }


    // ==========================================
    // PART 4 - SYNCHRONIZED COUNTER
    // ==========================================

    static class Day77SynchronizedCounter {

        private int count = 0;

        public synchronized void increment() {
            count++;
        }

        public void demonstrateCounter() {

            Runnable task = () -> {

                for (int i = 0; i < 100000; i++) {
                    increment();
                }
            };

            Thread t1 = new Thread(task);
            Thread t2 = new Thread(task);

            t1.start();
            t2.start();

            try {
                t1.join();
                t2.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            System.out.println("Synchronized counter result: " + count);
            System.out.println("Expected counter result: 200000");
        }
    }


    // ==========================================
    // PART 5 - HAPPENS-BEFORE DEMONSTRATION
    // ==========================================

    static class Day77HappensBeforeDemo {

        private int data = 0;
        private volatile boolean ready = false;

        public void demonstrateHappensBefore() {

            Thread writer = new Thread(() -> {

                data = 500;

                System.out.println("Writer updated data to 500");

                ready = true;
            });

            Thread reader = new Thread(() -> {

                while (!ready) {
                    // Wait for volatile flag
                }

                System.out.println("Reader observed ready = true");
                System.out.println("Reader read data: " + data);
            });

            reader.start();
            writer.start();

            try {
                writer.join();
                reader.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }


    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args) {

        System.out.println("\n========== PART 1 ==========");

        Day77TaskManager taskManager = new Day77TaskManager();
        taskManager.executeTask();


        System.out.println("\n========== PART 2 ==========");

        Day77SharedData sharedData = new Day77SharedData();
        sharedData.demonstrateVisibility();


        System.out.println("\n========== PART 3 ==========");

        Day77VolatileCounter volatileCounter =
                new Day77VolatileCounter();

        volatileCounter.demonstrateCounter();


        System.out.println("\n========== PART 4 ==========");

        Day77SynchronizedCounter synchronizedCounter =
                new Day77SynchronizedCounter();

        synchronizedCounter.demonstrateCounter();


        System.out.println("\n========== PART 5 ==========");

        Day77HappensBeforeDemo happensBefore =
                new Day77HappensBeforeDemo();

        happensBefore.demonstrateHappensBefore();


        System.out.println("\n========== DAY 77 COMPLETED ==========");
    }
}
