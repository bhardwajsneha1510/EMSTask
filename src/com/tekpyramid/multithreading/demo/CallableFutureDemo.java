package com.tekpyramid.multithreading.demo;
import java.util.concurrent.*;

public class CallableFutureDemo {

    public static void runDemo() {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            Thread.sleep(500);
            return 10;
        };

        Future<Integer> future = executor.submit(task);

        try {
            System.out.println("Result: " + future.get());
        } catch (InterruptedException | ExecutionException e) {
            System.out.println(e.getMessage());
        }

        executor.shutdown();
    }
}