package concurrency.semaphores;

public class Producer implements Runnable {
    private final SharedBuffer buffer;
    private final String[] items;

    public Producer(SharedBuffer buffer, String[] items) {
        this.buffer = buffer;
        this.items = items;
    }

    @Override
    public void run() {
        try {
            for (String item : items) {
                buffer.put(item);
                System.out.println("Produced: " + item);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}