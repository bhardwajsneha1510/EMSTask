package com.tekpyramid.multithreading.demo;

public class VolatileVisibilityDemo {

    private static volatile boolean running = true;

    public static void runDemo() {

        Thread worker = new Thread(() -> {
            while (running) {
                // waiting
            }
            System.out.println("Worker stopped");
        });

        worker.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }

        running = false;
    }
}