package com.codewithpratik.MultiThreading.ProducerConsumerIssue;

import java.util.Queue;

public class Producer implements Runnable {
    private Queue<Object> objects;
    private String name;
    private int maxSize;

    public Producer(Queue<Object> objects, String name, int maxSize) {
        this.objects = objects;
        this.name = name;
        this.maxSize = maxSize;
    }


    @Override
    public void run() {
        while (true) {
            if(objects.size() < maxSize) {
                System.out.println("Adding new producer "+name+" and total size is "+objects.size());
                objects.add(new Object());
            }
        }
    }
}
