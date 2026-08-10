package com.tekpyramid.application;
import com.tekpyramid.service.AuthenticationService;
import com.tekpyramid.service.EmployeeService;
import com.tekpyramid.service.ReportService;
import com.tekpyramid.service.impl.AuthenticationServiceImpl;
import com.tekpyramid.service.impl.EmployeeServiceImpl;
import com.tekpyramid.ui.DashboardMenu;
import com.tekpyramid.ui.EmployeeMenu;
import com.tekpyramid.ui.LoginMenu;
import com.tekpyramid.ui.MultithreadingMenu;

import java.util.Scanner;

public class EMSApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ReportService reportService = new ReportService(scanner);
        // ==========================================
        // SERVICE OBJECTS
        // ==========================================

        AuthenticationService authenticationService =
                new AuthenticationServiceImpl();

        EmployeeService employeeService =
                new EmployeeServiceImpl();

        MultithreadingMenu multithreadingMenu =
                new MultithreadingMenu(scanner);

        // ==========================================
        // UI OBJECTS
        // ==========================================

        LoginMenu loginMenu =
                new LoginMenu(
                        scanner,
                        authenticationService
                );

        EmployeeMenu employeeMenu =
                new EmployeeMenu(
                        scanner,
                        employeeService
                );

        DashboardMenu dashboardMenu =
                new DashboardMenu(scanner);

        // ==========================================
        // APPLICATION START
        // ==========================================

        displayWelcomeScreen();

        boolean applicationRunning = true;

        while (applicationRunning) {

            boolean authenticated = loginMenu.show();

            if (!authenticated) {

                System.out.println("Application is closing.");
                break;
            }

            boolean sessionActive = true;

            while (sessionActive) {

                int choice = dashboardMenu.showMenu();

                switch (choice) {

                    case 1:

                        employeeMenu.show();
                        break;

                    case 2:
                        reportService.showReportMenu(
                                employeeService.getAllEmployees()
                        );
                        break;

                    case 3:
                        multithreadingMenu.show();
                        break;


                    case 4:

                        System.out.println(
                                "\nYou have been logged out successfully."
                        );

                        sessionActive = false;
                        break;

                    case 5:

                        System.out.println(
                                "\nThank you for using EMS."
                        );

                        sessionActive = false;
                        applicationRunning = false;
                        break;

                    default:

                        System.out.println(
                                "Invalid dashboard choice."
                        );
                }
            }
        }

        scanner.close();
    }

    private static void displayWelcomeScreen() {

        System.out.println("==========================================");

        System.out.println("       TechNova Solutions Pvt. Ltd.");

        System.out.println("       Employee Management System");

        System.out.println("              Version 1.0");

        System.out.println("==========================================");

        System.out.println("Welcome to Employee Management System!");
    }
}
//package com.tekpyramid.application;

//import java.util.Scanner;
//
//import com.tekpyramid.service.AuthenticationService;
//import com.tekpyramid.service.EmployeeService;
//import com.tekpyramid.service.impl.AuthenticationServiceImpl;
//import com.tekpyramid.service.impl.EmployeeServiceImpl;
//import com.tekpyramid.ui.DashboardMenu;
//import com.tekpyramid.ui.EmployeeMenu;
//import com.tekpyramid.ui.LoginMenu;
//public class EMSApplication {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        // ==========================================
//        // SERVICE OBJECTS
//        // ==========================================
//
//        AuthenticationService authenticationService =new AuthenticationServiceImpl();
//
//        EmployeeService employeeService =new EmployeeServiceImpl();
//
//        // ==========================================
//        // UI OBJECTS
//        // ==========================================
//
//        LoginMenu loginMenu =
//                new LoginMenu(
//                        scanner,
//                        authenticationService
//                );
//
//        EmployeeMenu employeeMenu =
//                new EmployeeMenu(
//                        scanner,
//                        employeeService
//                );
//
//
//        DashboardMenu dashboardMenu =
//                new DashboardMenu(
//                        scanner,
//                        employeeMenu,
//                        employeeService
//                );
//        // ==========================================
//        // APPLICATION START
//        // ==========================================
//
//        displayWelcomeScreen();
//        boolean applicationRunning = true;
//        while (applicationRunning) {
//            boolean authenticated =
//                    loginMenu.show();
//
//            if (!authenticated) {
//
//                System.out.println("Application is closing.");
//
//                break;
//            }
//
//            boolean sessionActive = true;
//
//            while (sessionActive) {
//
//                int choice = dashboardMenu.showMenu();
//
//                switch (choice) {
//
//                    case 3:
//
//                        System.out.println(
//                                "\nYou have been logged out successfully."
//                        );
//
//                        sessionActive = false;
//
//                        break;
//
//                    case 4:
//
//                        System.out.println(
//                                "\nThank you for using EMS."
//                        );
//
//                        sessionActive = false;
//                        applicationRunning = false;
//
//                        break;
//                }
//            }
//        }
//
//        scanner.close();
//    }
//
//    private static void displayWelcomeScreen() {
//
//        System.out.println(
//                "=========================================="
//        );
//
//        System.out.println(
//                "       TechNova Solutions Pvt. Ltd."
//        );
//
//        System.out.println(
//                "       Employee Management System"
//        );
//
//        System.out.println(
//                "              Version 1.0"
//        );
//
//        System.out.println(
//                "=========================================="
//        );
//
//        System.out.println(
//                "Welcome to Employee Management System!"
//        );
//    }
