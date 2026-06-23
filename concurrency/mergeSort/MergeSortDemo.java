package concurrency.mergeSort;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MergeSortDemo {
    public static void main() throws InterruptedException {
        Random random = new Random();
        List<Integer> temp = random.ints(10, 0, 100)
                .boxed()
                .toList();
        List<Integer> list = new ArrayList<>(temp);
        ParallelMergeSort parallelMergeSort = new ParallelMergeSort(list);
        System.out.println("List before sorting");
        printList(list);
        parallelMergeSort.mergeSort(0, list.size() - 1);
        System.out.println("List after sorting");
        printList(list);
    }

    private static void printList(List<Integer> list) {
        for(Integer integer : list) {
            System.out.print(integer + " ");
        }
        System.out.println();
    }
}
