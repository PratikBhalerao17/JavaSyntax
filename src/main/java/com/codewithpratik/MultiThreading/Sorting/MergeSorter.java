package com.codewithpratik.MultiThreading.Sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class MergeSorter implements Callable<List<Integer>> {
    public ExecutorService executorService;
    public List<Integer> list;
    public MergeSorter(List<Integer> list, ExecutorService executorService) {
        this.list = list;
        this.executorService = executorService;
    }
    @Override
    public List<Integer> call() throws Exception {
        // 1. check size of list if 1 then return
        // 2. Divide into 2 parts
        // 3. Sort them using separate threads
        // 4. Merge both the parts and return

        //1. check size of list if 1 then return
        int n = list.size();
        if(n <= 1)
            return list;

        // 2. Divide into 2 parts
        List<Integer> leftList = list.subList(0, n/2);
        List<Integer> rightList = list.subList(n/2, n);

        MergeSorter leftSorter = new MergeSorter(leftList, executorService);
        MergeSorter rightSorter = new MergeSorter(rightList, executorService);

        // 3. Sort them using separate threads
        Future<List<Integer>> leftSortedFuture = executorService.submit(leftSorter);
        Future<List<Integer>> rightSortedFuture = executorService.submit(rightSorter);

        List<Integer> leftSortedList = leftSortedFuture.get();
        List<Integer> rightSortedList = rightSortedFuture.get();


        // 4. Merge both the parts and return
        int i = 0, j = 0;
        List<Integer> sortedList = new ArrayList<>();

        while (i < leftSortedList.size() && j < rightSortedList.size()) {
            if(leftSortedList.get(i) > rightSortedList.get(j)) {
                sortedList.add(rightSortedList.get(j++));
            }else{
                sortedList.add(leftSortedList.get(i++));
            }
        }

        while (i < leftSortedList.size()) {
            sortedList.add(leftSortedList.get(i++));
        }

        while (j < rightSortedList.size()) {
            sortedList.add(rightSortedList.get(j++));
        }

        return sortedList;
    }
}
