package com.codewithpratik.MultiThreading.Sorting;

import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<Integer> list = List.of(44,45,22,27,11,54,4,33,99,57,2,66);
        // Create executor service
        ExecutorService executorService = Executors.newCachedThreadPool();
        //create task
        MergeSorter sorter = new MergeSorter(list,executorService);
        Future<List<Integer>> sortedListFuture = executorService.submit(sorter);

        sortedListFuture.get().forEach(n -> System.out.println(n));

        executorService.shutdown();
    }
}
