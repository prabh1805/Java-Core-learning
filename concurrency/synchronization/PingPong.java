package concurrency.synchronization;

public class PingPong {
    private boolean isPing = true;

    public synchronized void ping() throws InterruptedException {
        while (!isPing) {
            wait();
        }
        System.out.println("Ping");
        isPing = false;
        notify();
    }

    public synchronized void pong() throws InterruptedException {
        while (isPing) {
            wait();
        }
        System.out.println("Pong");
        isPing = true;
        notify();
    }
}
