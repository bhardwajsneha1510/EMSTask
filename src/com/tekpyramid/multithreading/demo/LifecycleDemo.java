package com.tekpyramid.multithreading.demo;

public class LifecycleDemo {

    public static void runDemo() {

        Thread t = new Thread(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Interrupted");
            }
        }, "Lifecycle-Thread");

        System.out.println("Before start: " + t.getState());

        t.start();

        System.out.println("After start : " + t.getState());

        try {
            t.join();
        } catch (InterruptedException e) {
            System.out.println("Join interrupted");
        }

        System.out.println("After join  : " + t.getState());
    }
}