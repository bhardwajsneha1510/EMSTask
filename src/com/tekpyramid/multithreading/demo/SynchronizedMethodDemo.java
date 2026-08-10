package com.tekpyramid.multithreading.demo;

public class SynchronizedMethodDemo {

    public static void runDemo() {

        SharedSalaryCounter counter = new SharedSalaryCounter();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.incrementSafe();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }

        System.out.println("Expected Salary: 52000");
        System.out.println("Actual Salary  : " + counter.getSalary());
    }
}
