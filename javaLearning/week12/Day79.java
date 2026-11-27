
import java.util.*;
import java.util.concurrent.*;

// ==========================================
// DAY 79 - CONCURRENT COLLECTIONS
// ==========================================

public class Day79 {

    static List<Integer> normalList = new ArrayList<>();

    static List<Integer> synchronizedList =
            Collections.synchronizedList(new ArrayList<>());

    static EmployeeRegistry employeeRegistry =
            new EmployeeRegistry();

    static ListenerRegistry listenerRegistry =
            new ListenerRegistry();

    static ConcurrentHashMap<Integer, Integer> employeeCounts =
            new ConcurrentHashMap<>();

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" DAY 79 - CONCURRENT COLLECTIONS");
        System.out.println("==================================");

        demonstrateArrayList();
        demonstrateSynchronizedList();
        demonstrateConcurrentHashMap();
        demonstrateCopyOnWriteArrayList();
        demonstrateMerge();
        demonstrateConcurrentIteration();
        demonstrateBonusChallenge();

        System.out.println("\n==================================");
        System.out.println(" ALL DEMONSTRATIONS COMPLETED");
        System.out.println("==================================");
    }

    // ------------------------------------------
    // Helper: Start and join every worker
    // ------------------------------------------

    static void startAndJoin(Thread... threads) {

        List<Thread> startedThreads = new ArrayList<>();

        try {

            for (Thread thread : threads) {
                thread.start();
                startedThreads.add(thread);
            }

        } finally {

            boolean interrupted = false;

            for (Thread thread : startedThreads) {

                boolean joined = false;

                while (!joined) {

                    try {
                        thread.join();
                        joined = true;

                    } catch (InterruptedException e) {
                        interrupted = true;
                    }
                }
            }

            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // ==========================================
    // PART 1 - ARRAYLIST CONCURRENCY
    // ==========================================

    static void demonstrateArrayList() {

        System.out.println("\n1. ARRAYLIST CONCURRENCY");

        normalList.clear();

        Runnable task = () -> {

            for (int i = 0; i < 1000; i++) {
                normalList.add(i);
            }
        };

        Thread t1 = new Thread(task, "ArrayList-Worker-1");
        Thread t2 = new Thread(task, "ArrayList-Worker-2");

        startAndJoin(t1, t2);

        System.out.println("Actual size: " + normalList.size());
        System.out.println("Expected size: 2000 (not guaranteed)");

        System.out.println("ArrayList is not thread-safe.");
    }

    // ==========================================
    // PART 2 - SYNCHRONIZED LIST
    // ==========================================

    static void demonstrateSynchronizedList() {

        System.out.println("\n2. SYNCHRONIZED LIST");

        synchronizedList.clear();

        Runnable task = () -> {

            for (int i = 0; i < 1000; i++) {
                synchronizedList.add(i);
            }
        };

        Thread t1 = new Thread(task, "Sync-Worker-1");
        Thread t2 = new Thread(task, "Sync-Worker-2");

        startAndJoin(t1, t2);

        System.out.println(
                "Synchronized List size: " + synchronizedList.size()
        );

        System.out.println("Safe iteration:");

        synchronized (synchronizedList) {

            for (Integer number : synchronizedList) {

                if (number < 3) {
                    System.out.println(number);
                }
            }
        }

        System.out.println(
                "External synchronization protects iteration."
        );
    }

    // ==========================================
    // PART 3 - CONCURRENTHASHMAP
    // ==========================================

    static void demonstrateConcurrentHashMap() {

        System.out.println("\n3. CONCURRENTHASHMAP");

        Runnable task1 = () -> {

            for (int i = 1; i <= 1000; i++) {
                employeeRegistry.addEmployee(
                        i, "Employee " + i
                );
            }
        };

        Runnable task2 = () -> {

            for (int i = 1001; i <= 2000; i++) {
                employeeRegistry.addEmployee(
                        i, "Employee " + i
                );
            }
        };

        Thread t1 = new Thread(task1, "Employee-Worker-1");
        Thread t2 = new Thread(task2, "Employee-Worker-2");

        startAndJoin(t1, t2);

        System.out.println(
                "Total employees: " + employeeRegistry.size()
        );

        System.out.println(
                "Employee 101: " + employeeRegistry.getEmployee(101)
        );

        employeeRegistry.addIfAbsent(2001, "Rahul");

        System.out.println(
                "Employee 2001: " + employeeRegistry.getEmployee(2001)
        );

        employeeRegistry.getOrCreate(
                2002,
                id -> "Employee " + id
        );

        System.out.println(
                "Employee 2002: " + employeeRegistry.getEmployee(2002)
        );

        employeeRegistry.computeEmployee(
                2001,
                (id, name) -> name + " Updated"
        );

        System.out.println(
                "After compute(): " + employeeRegistry.getEmployee(2001)
        );

        String removed = employeeRegistry.removeEmployee(101);

        System.out.println("Removed employee: " + removed);

        System.out.println(
                "Employee 101 after removal: "
                        + employeeRegistry.getEmployee(101)
        );

        System.out.println(
                "Final employee registry size: "
                        + employeeRegistry.size()
        );
    }

    // ==========================================
    // PART 4 - COPYONWRITEARRAYLIST
    // ==========================================

    static void demonstrateCopyOnWriteArrayList() {

        System.out.println("\n4. COPYONWRITEARRAYLIST");

        listenerRegistry.register("EmailListener");
        listenerRegistry.register("SMSListener");
        listenerRegistry.register("PushListener");

        System.out.println("Starting snapshot iteration:");

        for (String listener : listenerRegistry.getListeners()) {

            System.out.println("Listener: " + listener);

            listenerRegistry.register("NewListener");
        }

        System.out.println("Final listener registry:");

        System.out.println(listenerRegistry.getListeners());

        System.out.println(
                "New listeners are not visited by the existing snapshot."
        );
    }

    // ==========================================
    // PART 5 - ATOMIC EMPLOYEE COUNTER
    // ==========================================

    static void demonstrateMerge() {

        System.out.println("\n5. ATOMIC EMPLOYEE COUNT USING MERGE");

        employeeCounts.clear();

        int numberOfThreads = 5;
        int incrementsPerThread = 1000;

        Thread[] workers = new Thread[numberOfThreads];

        Runnable task = () -> {

            for (int i = 0; i < incrementsPerThread; i++) {

                employeeCounts.merge(
                        101,
                        1,
                        Integer::sum
                );
            }
        };

        for (int i = 0; i < numberOfThreads; i++) {

            workers[i] = new Thread(
                    task,
                    "Counter-Worker-" + (i + 1)
            );
        }

        startAndJoin(workers);

        int actualCount = employeeCounts.get(101);

        System.out.println("Number of threads: " + numberOfThreads);
        System.out.println("Increments per thread: " + incrementsPerThread);
        System.out.println("Expected count: 5000");
        System.out.println("Actual count: " + actualCount);

        System.out.println(
                "merge() performs an atomic per-key update."
        );
    }

    // ==========================================
    // PART 6 - WEAKLY CONSISTENT ITERATION
    // ==========================================

    static void demonstrateConcurrentIteration() {

        System.out.println("\n6. CONCURRENT ITERATION");

        ConcurrentHashMap<Integer, String> map =
                new ConcurrentHashMap<>();

        map.put(101, "Rahul");
        map.put(102, "Priya");
        map.put(103, "Amit");

        CountDownLatch readerReady = new CountDownLatch(1);
        CountDownLatch writerDone = new CountDownLatch(1);

        Thread reader = new Thread(() -> {

            try {

                for (Integer id : map.keySet()) {

                    System.out.println(
                            "Reader: " + id + " : " + map.get(id)
                    );

                    if (id == 101) {

                        readerReady.countDown();

                        writerDone.await();
                    }
                }

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }

        }, "Map-Reader");

        Thread writer = new Thread(() -> {

            try {

                readerReady.await();

                map.put(104, "Sneha");

                System.out.println("Writer added employee 104");

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            } finally {

                writerDone.countDown();
            }

        }, "Map-Writer");

        startAndJoin(reader, writer);

        System.out.println("Final map: " + map);
        System.out.println("Final size: " + map.size());

        System.out.println(
                "Weakly consistent iterators tolerate concurrent updates."
        );
    }

    // ==========================================
    // PART 7 - BONUS CHALLENGE
    // 10 THREADS x 1000 INCREMENTS
    // ==========================================


    static void demonstrateBonusChallenge() {

        System.out.println("\n7. BONUS - CONCURRENT REGISTRATION");

        ConcurrentHashMap<Integer, Integer> registry =
                new ConcurrentHashMap<>();

        int numberOfThreads = 10;
        int incrementsPerThread = 1000;

        Thread[] workers = new Thread[numberOfThreads];

        for (int i = 0; i < numberOfThreads; i++) {

            workers[i] = new Thread(() -> {

                for (int j = 0; j < incrementsPerThread; j++) {

                    registry.merge(
                            101,
                            1,
                            Integer::sum
                    );
                }

                System.out.println(
                        Thread.currentThread().getName()
                                + " completed."
                );

            }, "Registration-Worker-" + (i + 1));
        }

        startAndJoin(workers);

        int actualCount = registry.get(101);

        int totalIncrements = registry.values()
                .stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("Number of threads: " + numberOfThreads);

        System.out.println(
                "Increments per thread: " + incrementsPerThread
        );

        System.out.println(
                "Total unique employees: " + registry.size()
        );

        System.out.println(
                "Employee 101 count: " + actualCount
        );

        System.out.println(
                "Expected employee count: 10000"
        );

        System.out.println(
                "Total increments: " + totalIncrements
        );
    }


}


// ==========================================
// EMPLOYEE REGISTRY CLASS
// ==========================================

class EmployeeRegistry {

    private final ConcurrentHashMap<Integer, String> employees =
            new ConcurrentHashMap<>();

    public void addEmployee(int id, String name) {
        employees.put(id, name);
    }

    public String getEmployee(int id) {
        return employees.get(id);
    }

    public String removeEmployee(int id) {
        return employees.remove(id);
    }

    public void addIfAbsent(int id, String name) {
        employees.putIfAbsent(id, name);
    }

    public String getOrCreate(
            int id,
            java.util.function.Function<Integer, String> function) {

        return employees.computeIfAbsent(id, function);
    }

    public void computeEmployee(
            int id,
            java.util.function.BiFunction<Integer, String, String> function) {

        employees.compute(id, function);
    }

    public int size() {
        return employees.size();
    }
}


// ==========================================
// LISTENER REGISTRY CLASS
// ==========================================

class ListenerRegistry {

    private final CopyOnWriteArrayList<String> listeners =
            new CopyOnWriteArrayList<>();

    public void register(String listener) {
        listeners.add(listener);
    }

    public void unregister(String listener) {
        listeners.remove(listener);
    }

    public List<String> getListeners() {

        return List.copyOf(listeners);
    }
}
