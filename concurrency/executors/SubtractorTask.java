package concurrency.executors;

import java.util.concurrent.Callable;

public class SubtractorTask implements Callable<Integer> {
    private int sum = 0;

    @Override
    public Integer call() throws Exception {
        for (int i = 1; i <= 50; i++) {
            sum += i;
        }
        return sum;
    }
    
}
