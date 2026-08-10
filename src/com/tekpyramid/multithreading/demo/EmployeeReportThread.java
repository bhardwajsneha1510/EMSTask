package com.tekpyramid.multithreading.demo;

public class EmployeeReportThread extends Thread{

    @Override
    public void run() {
        System.out.println("Employee report started");
        System.out.println("Thread: " + Thread.currentThread().getName());
        System.out.println("Employee report completed");
    }
}
