package concurrency.semaphores;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class SharedBuffer {
    private final Queue<String> buffer = new LinkedList<>();
    private final Semaphore itemAvailable;
    private final Semaphore spaceAvailable;

    public SharedBuffer(int capacity) {
        this.itemAvailable = new Semaphore(0);
        this.spaceAvailable = new Semaphore(capacity);
    }

    public void put(String item) throws InterruptedException {
        spaceAvailable.acquire();
        synchronized (buffer) {
            buffer.add(item);
        }
        itemAvailable.release();
    }

    public String take() throws InterruptedException {
        itemAvailable.acquire();
        String item;
        synchronized (buffer) {
            item = buffer.poll();
        }
        spaceAvailable.release();
        return item;
    }
}