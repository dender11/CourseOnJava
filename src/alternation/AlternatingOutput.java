package alternation;

public class AlternatingOutput {

    private static final Object LOCK = new Object();
    private static boolean firstThreadTurn = true;

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            while (true) {
                synchronized (LOCK) {

                    while (!firstThreadTurn) {
                        waitForTurn();
                    }

                    System.out.print("1");

                    firstThreadTurn = false;
                    LOCK.notifyAll();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            while (true) {
                synchronized (LOCK) {

                    while (firstThreadTurn) {
                        waitForTurn();
                    }

                    System.out.print("2");

                    firstThreadTurn = true;
                    LOCK.notifyAll();
                }
            }
        });

        thread1.start();
        thread2.start();
    }

    private static void waitForTurn() {
        try {
            LOCK.wait();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}