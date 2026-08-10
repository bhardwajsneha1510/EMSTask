package com.tekpyramid.multithreading.demo;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class InvokeAllInvokeAnyDemo {

    public static void runDemo() {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        List<Callable<String>> tasks = Arrays.asList(
                () -> "Total Employees Report",
                () -> "Active Employees Report",
                () -> "Average Salary Report"
        );

        try {
            List<Future<String>> results = executor.invokeAll(tasks);

            for (Future<String> result : results) {
                System.out.println(result.get());
            }

            String fastest = executor.invokeAny(tasks);
            System.out.println("Fastest: " + fastest);

        } catch (InterruptedException | ExecutionException e) {
            System.out.println(e.getMessage());
        }

        executor.shutdown();
    }
}
