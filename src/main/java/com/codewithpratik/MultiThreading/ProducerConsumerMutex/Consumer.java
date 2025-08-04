package com.codewithpratik.MultiThreading.ProducerConsumerMutex;

import java.util.Queue;

public class Consumer implements Runnable {
    private Queue<Object> objects;
    private String name;
    private int maxSize;

    public Consumer(Queue<Object> objects, String name, int maxSize) {
        this.objects = objects;
        this.name = name;
        this.maxSize = maxSize;
    }


    @Override
    public void run() {
        while (true) {
            synchronized (objects) {
                if (objects.size() > 0) {
                    System.out.println("Removing from consumer " + name + " and total size is " + objects.size());
                    objects.remove();
                }
            }
        }
    }
}
