package com.tekpyramid.multithreading.demo;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceDemo {

    public static void runDemo() {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        executor.submit(() ->
                System.out.println("Task 1 - "
                        + Thread.currentThread().getName()));

        executor.submit(() ->
                System.out.println("Task 2 - "
                        + Thread.currentThread().getName()));

        executor.submit(() ->
                System.out.println("Task 3 - "
                        + Thread.currentThread().getName()));

        executor.shutdown();
    }
}