package com.codewithpratik.MultiThreading.NumbersPrinter;

public class NumbersPrinter implements Runnable {
    int numberToPrint;
    public NumbersPrinter(int numberToPrint) {
        this.numberToPrint = numberToPrint;
    }
    @Override
    public void run() {
        System.out.println("Printing number  "+numberToPrint + " from thread "+ Thread.currentThread().getName());
    }
}
