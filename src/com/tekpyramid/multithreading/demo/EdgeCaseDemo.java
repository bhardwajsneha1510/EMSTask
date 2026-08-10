package com.tekpyramid.multithreading.demo;

public class EdgeCaseDemo {

    public static void runDemo() {

        Thread t = new Thread(() ->
                System.out.println("Direct run() executed by: "
                        + Thread.currentThread().getName()));

        t.run();

        try {
            t.start();
            t.start();
        } catch (IllegalThreadStateException e) {
            System.out.println("Cannot start a thread twice");
        }
    }
}