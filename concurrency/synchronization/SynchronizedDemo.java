package concurrency.synchronization;
public class SynchronizedDemo {
    public static void main(String[] args){
        Counter c = new Counter();
        Thread[] threads = new Thread[3];

        for(int i = 0; i < 3; i++){
            threads[i] = new Thread(c);
            threads[i].start();

        }

        for(int i = 0; i < 3; i++){
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Final count: " + c.getCount());
    }
}