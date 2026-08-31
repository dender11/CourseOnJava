package deadlock;

public class DeadLockExample {

    private static final Object LOCK_1 = new Object();
    private static final Object LOCK_2 = new Object();

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            synchronized (LOCK_1) {
                System.out.println("Thread 1 locked LOCK_1");

                sleep();

                System.out.println("Thread 1 is waiting for LOCK_2");

                synchronized (LOCK_2) {
                    System.out.println("Thread 1 locked LOCK_2");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (LOCK_2) {
                System.out.println("Thread 2 locked LOCK_2");

                sleep();

                System.out.println("Thread 2 is waiting for LOCK_1");

                synchronized (LOCK_1) {
                    System.out.println("Thread 2 locked LOCK_1");
                }
            }
        });

        thread1.start();
        thread2.start();
    }

    private static void sleep() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}