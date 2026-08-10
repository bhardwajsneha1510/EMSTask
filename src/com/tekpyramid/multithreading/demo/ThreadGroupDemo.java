package com.tekpyramid.multithreading.demo;

public class ThreadGroupDemo {

    public static void runDemo() {

        ThreadGroup group = new ThreadGroup("ReportWorkers");

        Runnable task = () -> System.out.println(
                Thread.currentThread().getName() + " running"
        );

        new Thread(group, task, "Worker-1").start();
        new Thread(group, task, "Worker-2").start();

        System.out.println("Group Name  : " + group.getName());
        System.out.println("Active Count: " + group.activeCount());
    }
}
