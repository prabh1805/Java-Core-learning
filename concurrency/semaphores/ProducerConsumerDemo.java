package concurrency.semaphores;

public class ProducerConsumerDemo {
    public static void main(String[] args) throws InterruptedException {
        SharedBuffer buffer = new SharedBuffer(3);
        String[] items = {"A", "B", "C", "D", "E"};

        Thread producerThread = new Thread(new Producer(buffer, items));
        Thread consumerThread = new Thread(new Consumer(buffer, items.length));

        producerThread.start();
        consumerThread.start();

        producerThread.join();
        consumerThread.join();
    }
}