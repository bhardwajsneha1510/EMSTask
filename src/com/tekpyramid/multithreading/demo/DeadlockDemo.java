package com.tekpyramid.multithreading.demo;

public class DeadlockDemo {

    private static final Object employeeLock = new Object();
    private static final Object reportLock = new Object();

    public static void runDemo() {

        Thread t1 = new Thread(() -> {
            synchronized (employeeLock) {
                synchronized (reportLock) {
                    System.out.println("Thread 1 completed safely");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (employeeLock) {
                synchronized (reportLock) {
                    System.out.println("Thread 2 completed safely");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
