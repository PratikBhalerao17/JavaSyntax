package com.codewithpratik.MultiThreading.ProducerConsumerSemaphore;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Producer implements Runnable {
    private Queue<Object> objects;
    private String name;
    private int maxSize;
    private Semaphore producerSemaphore;
    private Semaphore consumerSemaphore;

    public Producer(Queue<Object> objects, String name, int maxSize, Semaphore producerSemaphore, Semaphore consumerSemaphore) {
        this.objects = objects;
        this.name = name;
        this.maxSize = maxSize;
        this.producerSemaphore = producerSemaphore;
        this.consumerSemaphore = consumerSemaphore;
    }


    @Override
    public void run() {
        while (true) {
            try {
                producerSemaphore.acquire(); //producerSemaphore--
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
//            if (store.size() < maxSize) { // P1, P5, P4, P3
            System.out.println("Producer: " + this.name + " is producing, store size = " + objects.size());
            objects.add(new Object()); // p1 to p3 => 6 to 3
            consumerSemaphore.release(); // consumerSemaphore++
        }
    }
}
