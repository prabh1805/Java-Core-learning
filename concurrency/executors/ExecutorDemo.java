package concurrency.executors;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorDemo {
     static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Future<Integer> adderResult = executorService.submit(new AdderTask());
        Future<Integer> subtractorResult = executorService.submit(new SubtractorTask());

        try {
            Integer adderSum = adderResult.get();
            Integer subtractorSum = subtractorResult.get();

            System.out.println("Adder Task Result: " + adderSum);
            System.out.println("Subtractor Task Result: " + subtractorSum);
            System.out.println("Difference: " + (adderSum - subtractorSum));
        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
        } finally {
            executorService.shutdown();
        }
    }
}