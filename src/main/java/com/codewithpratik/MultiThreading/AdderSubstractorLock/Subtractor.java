package com.codewithpratik.MultiThreading.AdderSubstractorLock;

import java.util.Objects;
import java.util.concurrent.locks.Lock;

public class Subtractor implements Runnable{
    public SharedCount sharedCount;
    public Lock lock;
    public Subtractor(SharedCount sharedCount,Lock lock) {
        this.sharedCount = sharedCount;
        this.lock = lock;
    }

    @Override
    public void run() {
        for(int i = 1; i <= 1000000; i++) {
            lock.lock();
            sharedCount.count-=i;
            lock.unlock();
        }
    }
}
