package com.codewithpratik.MultiThreading.AdderSubstractorSyncMethod;

public class SharedCount {
    public int count = 0;

    public synchronized void increment(int i) {
        this.count+=i;
    }
}
