package concurrency.waitnotify;

public class AdderSubtractor {
    private int value = 0;
    private int previousValue = 0;
    private boolean isAdderTurn = true;

    public AdderSubtractor(int initialValue) {
        this.value = initialValue;
        this.previousValue = initialValue;
    }
    public synchronized void add() throws InterruptedException {
        while(!isAdderTurn){
            wait();
        }
        value++;
        previousValue = value - 1;
        isAdderTurn = false;
        notify();
    }
    public synchronized void subtract() throws InterruptedException {
        while(isAdderTurn){
            wait();
        }
        value--;
        previousValue = value + 1;
        isAdderTurn = true;
        notify();
    }

    public synchronized int getValue() throws InterruptedException {
        return value;
    }

    public synchronized int getPreviousValue() throws InterruptedException {
        return previousValue;
    }
}
