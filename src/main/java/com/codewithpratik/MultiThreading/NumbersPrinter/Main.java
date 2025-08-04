package com.codewithpratik.MultiThreading.NumbersPrinter;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        ExecutorService executorService1 = Executors.newFixedThreadPool(10);
        ExecutorService executorService = Executors.newCachedThreadPool();
        for(int i=1;i<=100;i++){
            NumbersPrinter numbersPrinter = new NumbersPrinter(i);
//            Thread t1 = new Thread(numbersPrinter);
//            t1.start();
            executorService.submit(numbersPrinter);

        }
    }
}
