package com.tekpyramid.multithreading.demo;

public class SharedSalaryCounter {

    private int salary = 50000;

    public void incrementUnsafe() {
        salary++;
    }

    public synchronized void incrementSafe() {
        salary++;
    }

    public int getSalary() {
        return salary;
    }
}
