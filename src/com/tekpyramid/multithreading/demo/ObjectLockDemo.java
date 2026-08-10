package com.tekpyramid.multithreading.demo;

public class ObjectLockDemo {

    public synchronized void print(String name) {
        System.out.println(name + " entered object lock");

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }

        System.out.println(name + " leaving object lock");
    }

    public static void runDemo() {

        ObjectLockDemo demo = new ObjectLockDemo();

        new Thread(() -> demo.print("T1")).start();
        new Thread(() -> demo.print("T2")).start();
    }
}