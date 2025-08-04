package com.codewithpratik.MultiThreading.HelloWorldPrinter;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World Printer by "+Thread.currentThread().getName());

        HelloWorldPrinter helloWorldPrinter = new HelloWorldPrinter();
        Thread thread1 = new Thread(helloWorldPrinter);
        thread1.start();


    }
}
