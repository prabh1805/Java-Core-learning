package concurrency.mergeSort;

import java.util.ArrayList;
import java.util.List;

public class ParallelMergeSort {
    List<Integer> list;

    public ParallelMergeSort(List<Integer> list) {
        this.list = list;
    }

    public void merge(int left, int mid, int right) {
        List<Integer> leftHalf = new ArrayList<>(list.subList(left, mid + 1));
        List<Integer> rightHalf = new ArrayList<>(list.subList(mid + 1, right + 1));

        List<Integer> ans = new ArrayList<>();
        int n = leftHalf.size();
        int m = rightHalf.size();

        int i = 0, j = 0;
        while (i < n && j < m) {
            if (leftHalf.get(i) <= rightHalf.get(j)) {
                ans.add(leftHalf.get(i++));
            }else{
                ans.add(rightHalf.get(j++));
            }
        }
        while (i < n) {
            ans.add(leftHalf.get(i++));
        }
        while (j < m) {
            ans.add(rightHalf.get(j++));
        }

        for(int k = left; k <= right; k++){
            list.set(k, ans.get(k - left));
        }
    }
    public void mergeSort(int start, int end) throws InterruptedException {
        if (start >= end) return;

        int mid = (start + end) / 2;

        Thread t1 = new Thread(() -> {
            try {
                mergeSort(start, mid);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                mergeSort(mid + 1, end);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        merge(start, mid, end);
    }

}
