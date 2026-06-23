package concurrency.mergeSort;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorMergeSort implements Callable<List<Integer>> {

    List<Integer> list = new ArrayList<>();
    ExecutorService ex;

    public ExecutorMergeSort(List<Integer> list, ExecutorService ex) {
        this.list = list;
        this.ex = ex;
    }

    @Override
    public List<Integer> call() throws Exception {
        if(list.size() < 2) {
            return list;
        }
        int mid = list.size() / 2;
        List<Integer> left = list.subList(0, mid + 1);
        List<Integer> right = list.subList(mid, list.size() + 1);

        ExecutorMergeSort m1 = new ExecutorMergeSort(left, ex);
        ExecutorMergeSort m2 = new ExecutorMergeSort(right, ex);

        Future<List<Integer>> f1 = ex.submit(m1);
        Future<List<Integer>> f2 = ex.submit(m2);

        left = f1.get();
        right = f2.get();

        List<Integer> ans = new ArrayList<>();
        int i = 0, j = 0;
        while(i < left.size() && j < right.size()) {
            if(left.get(i) <= right.get(j)) {
                ans.add(left.get(i++));
            }else{
                ans.add(right.get(j++));
            }
        }
        while(i < left.size()) {
            ans.add(left.get(i++));
        }
        while(j < right.size()) {
            ans.add(right.get(j++));
        }
        return ans;
    }
}
