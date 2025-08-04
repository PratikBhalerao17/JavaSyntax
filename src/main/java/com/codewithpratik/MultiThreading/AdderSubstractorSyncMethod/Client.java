package com.codewithpratik.MultiThreading.AdderSubstractorSyncMethod;

import java.util.concurrent.ConcurrentHashMap;

public class Client {
    //Create 2 threads and assign the task to it
    // create object of sharedcount
    // Adder will add value to same object and substractor will subtract from 1 to 100.

    public static void main(String[] args) throws InterruptedException {
        SharedCount sharedCount = new SharedCount();
        Adder adder = new Adder(sharedCount);
        Subtractor subtractor = new Subtractor(sharedCount);
        Thread t1 = new Thread(subtractor);
        Thread t2= new Thread(adder);

        t1.start();
        t2.start();

        t1.join();
        t2.join();


        System.out.println(sharedCount.count);
        StringBuffer stringBuffer = new StringBuffer();
    }
}
