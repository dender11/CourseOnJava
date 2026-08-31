package livelock;

public class LiveLockExample {

    public static void main(String[] args) {

        Worker worker1 = new Worker("Worker 1");
        Worker worker2 = new Worker("Worker 2");

        SharedResource resource = new SharedResource(worker1);

        Thread thread1 = new Thread(
                () -> worker1.work(resource, worker2)
        );

        Thread thread2 = new Thread(
                () -> worker2.work(resource, worker1)
        );

        thread1.start();
        thread2.start();
    }

    private static class Worker {

        private final String name;
        private volatile boolean active = true;

        public Worker(String name) {
            this.name = name;
        }

        public boolean isActive() {
            return active;
        }

        public void work(
                SharedResource resource,
                Worker otherWorker
        ) {
            while (active) {

                if (resource.getOwner() != this) {
                    Thread.yield();
                    continue;
                }

                if (otherWorker.isActive()) {
                    System.out.println(
                            name + " gives resource to "
                                    + otherWorker.name
                    );

                    resource.setOwner(otherWorker);
                    Thread.yield();
                    continue;
                }

                System.out.println(name + " is working");
                active = false;
                resource.setOwner(otherWorker);
            }
        }
    }

    private static class SharedResource {

        private volatile Worker owner;

        public SharedResource(Worker owner) {
            this.owner = owner;
        }

        public Worker getOwner() {
            return owner;
        }

        public void setOwner(Worker owner) {
            this.owner = owner;
        }
    }
}