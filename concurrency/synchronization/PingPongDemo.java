package concurrency.synchronization;

public class PingPongDemo {
    public static void main(String[] args) {
        PingPong pingPong = new PingPong();

        Thread pingThread = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    pingPong.ping();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread pongThread = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    pingPong.pong();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        pingThread.start();
        pongThread.start();

        try {
            pingThread.join();
            pongThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
