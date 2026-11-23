import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.*;

public class Day81 {

    // PART 1: Bank Account Using ReentrantLock

    static class BankAccount {

        private double balance;
        private final ReentrantLock lock = new ReentrantLock();

        public BankAccount(double balance) {
            if (balance < 0) {
                throw new IllegalArgumentException("Invalid initial balance");
            }
            this.balance = balance;
        }

        public void deposit(double amount) {
            if (amount <= 0 || !Double.isFinite(amount)) {
                throw new IllegalArgumentException("Invalid deposit amount");
            }

            lock.lock();
            try {
                balance += amount;
                System.out.println("Deposited: " + amount);
            } finally {
                lock.unlock();
            }
        }

        public boolean withdraw(double amount) {
            if (amount <= 0 || !Double.isFinite(amount)) {
                throw new IllegalArgumentException("Invalid withdrawal amount");
            }

            lock.lock();
            try {
                if (balance >= amount) {
                    balance -= amount;
                    System.out.println("Withdrawn: " + amount);
                    return true;
                }

                System.out.println("Insufficient balance.");
                return false;

            } finally {
                lock.unlock();
            }
        }

        public double getBalance() {
            lock.lock();
            try {
                return balance;
            } finally {
                lock.unlock();
            }
        }

        ReentrantLock getLock() {
            return lock;
        }

        void performLockedTransaction(double amount) {
            if (!lock.isHeldByCurrentThread()) {
                throw new IllegalStateException("Lock not acquired");
            }

            if (balance >= amount) {
                balance -= amount;
                System.out.println("Transaction successful: " + amount);
            } else {
                System.out.println("Transaction failed: Insufficient balance.");
            }
        }
    }


    // PART 2: Transaction Service Using tryLock

    static class TransactionService {

        private final BankAccount account;

        public TransactionService(BankAccount account) {
            this.account = account;
        }

        public void processTransaction() {
            ReentrantLock lock = account.getLock();

            if (lock.tryLock()) {
                try {
                    System.out.println("Lock acquired. Processing transaction...");
                    account.performLockedTransaction(100);
                } finally {
                    lock.unlock();
                }
            } else {
                System.out.println("Account is busy. Try again later.");
            }
        }

        public void processTransactionWithTimeout() {
            ReentrantLock lock = account.getLock();

            try {
                if (lock.tryLock(2, TimeUnit.SECONDS)) {
                    try {
                        System.out.println("Lock acquired. Processing transaction...");
                        account.performLockedTransaction(100);
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println("Unable to acquire lock. Request timed out.");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Transaction interrupted.");
            }
        }
    }


    // PART 3: Product Cache Using ReadWriteLock

    static class ProductCache {

        private final Map<Integer, String> products = new HashMap<>();
        private final ReadWriteLock lock = new ReentrantReadWriteLock();

        public void addProduct(int id, String name) {
            lock.writeLock().lock();
            try {
                products.put(id, name);
                System.out.println("Product added: " + name);
            } finally {
                lock.writeLock().unlock();
            }
        }

        public String getProduct(int id) {
            lock.readLock().lock();
            try {
                return products.get(id);
            } finally {
                lock.readLock().unlock();
            }
        }

        public void removeProduct(int id) {
            lock.writeLock().lock();
            try {
                products.remove(id);
                System.out.println("Product removed: " + id);
            } finally {
                lock.writeLock().unlock();
            }
        }

        public void displayProducts() {
            lock.readLock().lock();
            try {
                System.out.println("Available Products: " + products);
            } finally {
                lock.readLock().unlock();
            }
        }
    }


    // PART 4: Database Connection Pool Using Semaphore

    static class DatabaseConnectionPool {

        private final Semaphore semaphore = new Semaphore(3);

        public void connect(int userId) {
            boolean acquired = false;

            try {
                semaphore.acquire();
                acquired = true;

                System.out.println("User " + userId + " connected to database.");

                Thread.sleep(2000);

                System.out.println("User " + userId + " completed database operation.");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("User " + userId + " was interrupted.");

            } finally {
                if (acquired) {
                    semaphore.release();
                    System.out.println("User " + userId + " released connection.");
                }
            }
        }

        public int getAvailableConnections() {
            return semaphore.availablePermits();
        }

        // BONUS: Timed Resource Acquisition

        public void connectWithTimeout(int userId) {
            boolean acquired = false;

            try {
                acquired = semaphore.tryAcquire(2, TimeUnit.SECONDS);

                if (acquired) {
                    System.out.println("User " + userId + " acquired connection.");

                    Thread.sleep(2000);

                    System.out.println("User " + userId + " completed database operation.");
                } else {
                    System.out.println("Connection unavailable. Request timed out.");
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("User " + userId + " interrupted.");

            } finally {
                if (acquired) {
                    semaphore.release();
                    System.out.println("User " + userId + " released connection.");
                }
            }
        }
    }


    // PART 5: Application Startup Using CountDownLatch

    static class ApplicationStartup {

        private final CountDownLatch latch = new CountDownLatch(3);

        public void startApplication() {

            Thread databaseThread = new Thread(() -> {
                try {
                    System.out.println("Database initialization started.");
                    Thread.sleep(1000);
                    System.out.println("Database initialization completed.");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Database initialization interrupted.");
                } finally {
                    latch.countDown();
                }
            }, "Database-Thread");

            Thread cacheThread = new Thread(() -> {
                try {
                    System.out.println("Cache initialization started.");
                    Thread.sleep(1500);
                    System.out.println("Cache initialization completed.");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Cache initialization interrupted.");
                } finally {
                    latch.countDown();
                }
            }, "Cache-Thread");

            Thread configThread = new Thread(() -> {
                try {
                    System.out.println("Configuration initialization started.");
                    Thread.sleep(2000);
                    System.out.println("Configuration initialization completed.");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Configuration initialization interrupted.");
                } finally {
                    latch.countDown();
                }
            }, "Configuration-Thread");

            databaseThread.start();
            cacheThread.start();
            configThread.start();

            try {
                System.out.println("Main thread waiting for initialization...");

                latch.await();

                databaseThread.join();
                cacheThread.join();
                configThread.join();

                System.out.println("Application started successfully");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Application startup interrupted.");
            }
        }
    }


    // PART 6: Parallel Processing Using CyclicBarrier

    static class ParallelProcessor {

        private final CyclicBarrier barrier;

        public ParallelProcessor() {
            barrier = new CyclicBarrier(3, new Runnable() {

                private int round = 0;

                @Override
                public void run() {
                    round++;
                    System.out.println("\nAll workers completed round " + round);
                    System.out.println();
                }
            });
        }

        public void startProcessing() {

            List<Thread> workers = new ArrayList<>();

            for (int i = 1; i <= 3; i++) {

                final int workerId = i;

                Thread worker = new Thread(() -> {
                    try {
                        for (int round = 1; round <= 3; round++) {
                            System.out.println(
                                    "Worker " + workerId + " completed round " + round
                            );

                            barrier.await();
                        }

                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.out.println("Worker " + workerId + " interrupted.");

                    } catch (BrokenBarrierException e) {
                        System.out.println("Worker " + workerId + ": Barrier broken.");
                    }
                }, "Worker-" + workerId);

                workers.add(worker);
                worker.start();
            }

            for (Thread worker : workers) {
                try {
                    worker.join();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Main thread interrupted.");
                    return;
                }
            }
        }
    }


    // MAIN METHOD

    public static void main(String[] args) {

        System.out.println("========== DAY 81 PRACTICAL ASSIGNMENT ==========");


        // PART 1

        System.out.println("\n===== PART 1: BANK ACCOUNT =====");

        BankAccount account = new BankAccount(1000);

        account.deposit(500);
        account.withdraw(200);

        System.out.println("Final Bank Balance: " + account.getBalance());


        // PART 2

        System.out.println("\n===== PART 2: TRY LOCK =====");

        TransactionService service = new TransactionService(account);

        service.processTransaction();
        service.processTransactionWithTimeout();

        System.out.println("Balance after transactions: " + account.getBalance());


        // PART 3

        System.out.println("\n===== PART 3: PRODUCT CACHE =====");

        ProductCache cache = new ProductCache();

        cache.addProduct(101, "Laptop");
        cache.addProduct(102, "Mobile");
        cache.addProduct(103, "Keyboard");

        cache.displayProducts();

        System.out.println("Product 101: " + cache.getProduct(101));

        cache.removeProduct(102);
        cache.displayProducts();


        // PART 4

        System.out.println("\n===== PART 4: SEMAPHORE =====");

        DatabaseConnectionPool pool = new DatabaseConnectionPool();

        List<Thread> connectionThreads = new ArrayList<>();

        for (int i = 1; i <= 8; i++) {
            final int userId = i;

            Thread thread = new Thread(
                    () -> pool.connect(userId),
                    "User-" + userId
            );

            connectionThreads.add(thread);
            thread.start();
        }

        for (Thread thread : connectionThreads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println(
                "Available connections: " + pool.getAvailableConnections()
        );


        // BONUS

        System.out.println("\n===== BONUS: TIMED ACQUISITION =====");

        List<Thread> bonusThreads = new ArrayList<>();

        for (int i = 1; i <= 8; i++) {
            final int userId = i;

            Thread thread = new Thread(
                    () -> pool.connectWithTimeout(userId),
                    "Bonus-User-" + userId
            );

            bonusThreads.add(thread);
            thread.start();
        }

        for (Thread thread : bonusThreads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }


        // PART 5

        System.out.println("\n===== PART 5: COUNTDOWN LATCH =====");

        ApplicationStartup startup = new ApplicationStartup();
        startup.startApplication();


        // PART 6

        System.out.println("\n===== PART 6: CYCLIC BARRIER =====");

        ParallelProcessor processor = new ParallelProcessor();
        processor.startProcessing();


        System.out.println("\n========== DAY 81 COMPLETED ==========");
    }
}