package com.codewithpratik.MultiThreading.Synchronization.AdderSubstractor;

import java.util.concurrent.Callable;

public class Adder implements Runnable {
    public SharedCount sharedCount;
    public Adder(SharedCount sharedCount) {
        this.sharedCount = sharedCount;
    }

    @Override
    public void run() {
        for(int i = 1; i <= 10000; i++) {
            sharedCount.count+=i;
        }
    }

}
