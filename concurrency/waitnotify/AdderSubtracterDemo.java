package concurrency.waitnotify;

public class AdderSubtracterDemo {

    public static void main(String[] args) throws InterruptedException {
        AdderSubtractor adderSubtractor = new AdderSubtractor(5);

        Thread adderThread = new Thread(() -> runAdder(adderSubtractor));
        Thread subtractorThread = new Thread(() -> runSubtractor(adderSubtractor));

        adderThread.start();
        subtractorThread.start();

        try {
            adderThread.join();
            subtractorThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Final Value: " + adderSubtractor.getValue());
    }

    private static void runAdder(AdderSubtractor as) {
        try {
            for (int i = 0; i < 10; i++) {
                as.add();
                System.out.println("Added 1 -> value is now: " + as.getValue());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void runSubtractor(AdderSubtractor as) {
        try {
            for (int i = 0; i < 10; i++) {
                as.subtract();
                System.out.println("Subtracted 1 -> value is now: " + as.getValue());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}