package com.codewithpratik.MultiThreading.Synchronization.AdderSubstractor;

public class Subtractor implements Runnable{
    public SharedCount sharedCount;
    public Subtractor(SharedCount sharedCount) {
        this.sharedCount = sharedCount;
    }

    @Override
    public void run() {
        for(int i = 1; i <= 10000; i++) {
            sharedCount.count-=i;
        }
    }
}
