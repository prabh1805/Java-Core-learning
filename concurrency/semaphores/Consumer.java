package concurrency.semaphores;

public class Consumer implements Runnable {
    private final SharedBuffer buffer;
    private final int count;

    public Consumer(SharedBuffer buffer, int count) {
        this.buffer = buffer;
        this.count = count;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < count; i++) {
                String item = buffer.take();
                System.out.println("Consumed: " + item);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}