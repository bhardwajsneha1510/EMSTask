package com.tekpyramid.ui;
import com.tekpyramid.multithreading.demo.*;
import java.util.Scanner;

public class MultithreadingMenu {

    private final Scanner scanner;

    public MultithreadingMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void show() {

        boolean running = true;

        while (running) {

            System.out.println("\\n========== MULTITHREADING DEMO ==========");
            System.out.println("1. Thread and Runnable");
            System.out.println("2. Lifecycle Demo");
            System.out.println("3. Race Condition");
            System.out.println("4. Synchronized Method Demo");
            System.out.println("5. Object Lock Demo");
            System.out.println("6. Class Lock Demo");
            System.out.println("7. Deadlock Demo");
            System.out.println("8. ThreadGroup Demo");
            System.out.println("9. ExecutorService Demo");
            System.out.println("10. Callable Future Demo");
            System.out.println("11. invokeAll / invokeAny Demo");
            System.out.println("12. Volatile Visibility Demo");
            System.out.println("13. Edge Case Demo");
            System.out.println("0. Back");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: ThreadRunnableDemo.runDemo(); break;
                case 2: LifecycleDemo.runDemo(); break;
                case 3: RaceConditionDemo.runDemo(); break;
                case 4: SynchronizedMethodDemo.runDemo(); break;
                case 5: ObjectLockDemo.runDemo(); break;
                case 6: ClassLockDemo.runDemo(); break;
                case 7: DeadlockDemo.runDemo(); break;
                case 8: ThreadGroupDemo.runDemo(); break;
                case 9: ExecutorServiceDemo.runDemo(); break;
                case 10: CallableFutureDemo.runDemo(); break;
                case 11: InvokeAllInvokeAnyDemo.runDemo(); break;
                case 12: VolatileVisibilityDemo.runDemo(); break;
                case 13: EdgeCaseDemo.runDemo(); break;
                case 0: running = false; break;
                default: System.out.println("Invalid choice");
            }
        }
    }
}