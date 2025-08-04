package com.codewithpratik.MultiThreading.ProducerConsumerIssue;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class Client {
    public static void main(String[] args) {
        Queue<Object> objects = new ArrayDeque<>();
        int maxSize = 10;

        //create multiple producers and consumers
        Producer p1 = new Producer(objects,"P1",maxSize);
        Producer p2 = new Producer(objects,"P2",maxSize);
        Producer p3 = new Producer(objects,"P3",maxSize);
        Producer p4 = new Producer(objects,"P4",maxSize);
        Producer p5 = new Producer(objects,"P5",maxSize);

        Consumer c1 = new Consumer(objects,"C1",maxSize);
        Consumer c2 = new Consumer(objects,"C2",maxSize);
        Consumer c3 = new Consumer(objects,"C3",maxSize);
        Consumer c4 = new Consumer(objects,"C4",maxSize);
        Consumer c5 = new Consumer(objects,"C5",maxSize);

        new Thread(p1).start();
        new Thread(p2).start();
        new Thread(p3).start();
        new Thread(p4).start();
        new Thread(p5).start();
        new Thread(c1).start();
        new Thread(c2).start();
        new Thread(c3).start();
        new Thread(c4).start();
        new Thread(c5).start();

    }
}
