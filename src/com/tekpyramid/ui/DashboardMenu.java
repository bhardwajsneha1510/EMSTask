package com.tekpyramid.ui;
import java.util.Scanner;

public class DashboardMenu {

    private final Scanner scanner;

    public DashboardMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public int showMenu() {

        System.out.println("\n========== DASHBOARD ==========");
        System.out.println("1. Employee Management");
        System.out.println("2. Reports");
        System.out.println("3. Logout");
        System.out.println("4. Exit Application");
        System.out.println("================================");
        System.out.print("Enter your choice: ");

        return Integer.parseInt(scanner.nextLine());
    }
}

//package com.tekpyramid.ui;
//
//import com.tekpyramid.service.EmployeeService;
//import com.tekpyramid.service.ReportService;
//import com.tekpyramid.service.impl.EmployeeServiceImpl;
//
//import java.util.Scanner;
//
//public class DashboardMenu {
//
////    private final Scanner scanner;
////    private final EmployeeMenu employeeMenu;
//
//
//    private final Scanner scanner;
//    private final EmployeeMenu employeeMenu;
//    private final EmployeeService employeeService;
//    private final ReportService reportService;
//
//    public DashboardMenu(
//            Scanner scanner,
//            EmployeeMenu employeeMenu,
//            EmployeeService employeeService) {
//
//        this.scanner = scanner;
//        this.employeeMenu = employeeMenu;
//        this.employeeService = employeeService;
//        this.reportService = new ReportService();
//    }
//
//    public int showMenu() {
//
//        while (true) {
//            System.out.println("\\n========== DASHBOARD ==========");
//            System.out.println("1. Employee Management");
//            System.out.println("2. Reports");
//            System.out.println("3. Logout");
//            System.out.println("4. Exit Application");
//            System.out.println("================================");
//            System.out.print("Enter your choice: ");
//
//            int choice = Integer.parseInt(scanner.nextLine());
//
//            switch (choice) {
//                case 1:
//                    employeeMenu.show();
//                    break;
//
//                case 2:
//                    reportService.generateReports(
//                            employeeService.getAllEmployees()
//                    );
//                    break;
//
//                case 3:
//                    System.out.println("Logged out successfully.");
//                    return;
//
//                case 4:
//                    System.out.println("Thank you for using EMS.");
//                    System.exit(0);
//                    break;
//
//                default:
//                    System.out.println("Invalid choice.");
//            }
//        }
//    }
//}