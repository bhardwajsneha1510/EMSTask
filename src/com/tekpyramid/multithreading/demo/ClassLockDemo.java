package com.tekpyramid.multithreading.demo;

public class ClassLockDemo {

    private static int nextId = 1;

    public static synchronized String generateId() {
        return "EMP" + nextId++;
    }

    public static void runDemo() {

        Runnable task = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName()
                        + " - " + generateId());
            }
        };

        new Thread(task, "Generator-1").start();
        new Thread(task, "Generator-2").start();
    }
}
