package com.tekpyramid.multithreading.demo;

public class ThreadRunnableDemo {

    public static void runDemo() {

        try {
            EmployeeReportThread t1 = new EmployeeReportThread();
            t1.setName("Report-Thread");

            Thread t2 = new Thread(
                    new EmployeeReportTask(),
                    "Report-Runnable"
            );

            t1.start();
            t2.start();

            t1.join();
            t2.join();

        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }
    }
}
