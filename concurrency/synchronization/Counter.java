package concurrency.synchronization;

public class Counter implements Runnable {
    private int count = 0;

   @Override
    public void run() {
        synchronized (this) {
            for(int i = 0; i < 10000000; i++) {
                count++;
            }
        }
    }
    public int getCount() {
        return count;
    }
}