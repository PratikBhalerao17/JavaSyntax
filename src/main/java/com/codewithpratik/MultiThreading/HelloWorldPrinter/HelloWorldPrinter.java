package com.codewithpratik.MultiThreading.HelloWorldPrinter;

public class HelloWorldPrinter implements Runnable{
    @Override
    public void run() {
        System.out.println("Hello World Printer by "+Thread.currentThread().getName());
    }
}
