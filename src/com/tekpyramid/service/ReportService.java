package com.tekpyramid.service;

import com.tekpyramid.model.Employee;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ReportService {

    private final Scanner scanner;

    public ReportService(Scanner scanner) {
        this.scanner = scanner;
    }

    public void showReportMenu(List<Employee> employees) {

        if (employees == null || employees.isEmpty()) {
            System.out.println("No employee data available.");
            return;
        }

        boolean reportMenu = true;

        while (reportMenu) {

            System.out.println("========== REPORT MENU ==========");
            System.out.println("1. Total Employees");
            System.out.println("2. Active Employees");
            System.out.println("3. Inactive Employees");
            System.out.println("4. Suspended Employees");
            System.out.println("5. Department-wise Count");
            System.out.println("6. Employee Type-wise Count");
            System.out.println("7. Salary Report");
            System.out.println("8. Back to Dashboard");
            System.out.println("=================================");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    System.out.println("Total Employees: " + employees.size());
                    break;

                case 2:
                    showEmployeesByStatus(employees, "Active");
                    break;

                case 3:
                    showEmployeesByStatus(employees, "Inactive");
                    break;

                case 4:
                    showEmployeesByStatus(employees, "Suspended");
                    break;

                case 5:
                    showDepartmentWiseCount(employees);
                    break;

                case 6:
                    showEmployeeTypeWiseCount(employees);
                    break;

                case 7:
                    showSalaryReport(employees);
                    break;

                case 8:
                    reportMenu = false;
                    break;

                default:
                    System.out.println("Invalid report choice.");
            }
        }
    }

    // =========================================
    // STATUS REPORT
    // =========================================

    private void showEmployeesByStatus(List<Employee> employees, String status) {

        System.out.println("---- " + status.toUpperCase() + " EMPLOYEES ----");

        int count = 0;

        for (Employee employee : employees) {

            if (employee.getEmploymentStatus().equalsIgnoreCase(status)) {

                System.out.println(
                        employee.getEmployeeId() + " | " +
                                employee.getEmployeeName() + " | " +
                                employee.getDepartment()
                );

                count++;
            }
        }

        System.out.println("Total " + status + " Employees: " + count);
    }

    // =========================================
    // DEPARTMENT REPORT
    // =========================================

    private void showDepartmentWiseCount(List<Employee> employees) {

        Map<String, Integer> departmentCount = new HashMap<>();

        for (Employee employee : employees) {

            String department = employee.getDepartment();

            if (departmentCount.containsKey(department)) {

                departmentCount.put(department,
                        departmentCount.get(department) + 1);

            } else {

                departmentCount.put(department, 1);
            }
        }

        System.out.println("---- DEPARTMENT-WISE COUNT ----");

        for (Map.Entry<String, Integer> entry : departmentCount.entrySet()) {

            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // =========================================
    // EMPLOYEE TYPE REPORT
    // =========================================

    private void showEmployeeTypeWiseCount(List<Employee> employees) {

        Map<String, Integer> typeCount = new HashMap<>();

        for (Employee employee : employees) {

            String type = employee.getEmployeeType();

            if (typeCount.containsKey(type)) {

                typeCount.put(type, typeCount.get(type) + 1);

            } else {

                typeCount.put(type, 1);
            }
        }

        System.out.println("---- EMPLOYEE TYPE-WISE COUNT ----");

        for (Map.Entry<String, Integer> entry : typeCount.entrySet()) {

            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // =========================================
    // SALARY REPORT
    // =========================================

    private void showSalaryReport(List<Employee> employees) {

        double highest = employees.get(0).getSalary();
        double lowest = employees.get(0).getSalary();
        double total = 0;

        for (Employee employee : employees) {

            double salary = employee.getSalary();

            if (salary > highest) {
                highest = salary;
            }

            if (salary < lowest) {
                lowest = salary;
            }

            total += salary;
        }

        double average = total / employees.size();

        System.out.println("---- SALARY REPORT ----");
        System.out.println("Highest Salary : " + highest);
        System.out.println("Lowest Salary  : " + lowest);
        System.out.println("Average Salary : " + average);
    }
}

//public class ReportService {
//
//    public void generateReports(List<Employee> employees) {
//
//        // ==========================================
//        // NO DATA CHECK
//        // ==========================================
//
//        if (employees == null || employees.isEmpty()) {
//            System.out.println("\nNo employee data available.");
//            return;
//        }
//        // ==========================================
//        // STATUS COUNTS
//        // ==========================================
//
//        int active = 0;
//        int inactive = 0;
//        int suspended = 0;
//
//        // ==========================================
//        // HASHMAP REPORTS
//        // ==========================================
//
//        Map<String, Integer> departmentCount = new HashMap<>();
//        Map<String, Integer> employeeTypeCount = new HashMap<>();
//
//        // ==========================================
//        // SALARY CALCULATIONS
//        // ==========================================
//
//        double highestSalary = employees.get(0).getSalary();
//        double lowestSalary = employees.get(0).getSalary();
//        double totalSalary = 0;
//
//        // ==========================================
//        // PROCESS EMPLOYEES
//        // ==========================================
//
//        for (int i = 0; i < employees.size(); i++) {
//
//            Employee employee = employees.get(i);
//            // --------------------------------------
//            // STATUS REPORT
//            // --------------------------------------
//
//            String status = employee.getEmploymentStatus();
//
//            if ("ACTIVE".equalsIgnoreCase(status)) {
//                active++;
//
//            } else if ("INACTIVE".equalsIgnoreCase(status)) {
//                inactive++;
//
//            } else if ("SUSPENDED".equalsIgnoreCase(status)) {
//                suspended++;
//            }
//
//            // --------------------------------------
//            // DEPARTMENT-WISE COUNT
//            // --------------------------------------
//
//            String department = employee.getDepartment();
//
//            if (departmentCount.containsKey(department)) {
//                int count = departmentCount.get(department);
//
//                departmentCount.put(department, count + 1);
//
//            } else {
//
//                departmentCount.put(department, 1);
//            }
//
//            // --------------------------------------
//            // EMPLOYEE TYPE-WISE COUNT
//            // --------------------------------------
//
//            String employeeType = employee.getEmployeeType();
//
//            if (employeeTypeCount.containsKey(employeeType)) {
//
//                int count = employeeTypeCount.get(employeeType);
//
//                employeeTypeCount.put(employeeType, count + 1);
//
//            } else {
//
//                employeeTypeCount.put(employeeType, 1);
//            }
//
//            // --------------------------------------
//            // SALARY REPORT
//            // --------------------------------------
//
//            double salary = employee.getSalary();
//
//            if (salary > highestSalary) {
//                highestSalary = salary;
//            }
//
//            if (salary < lowestSalary) {
//                lowestSalary = salary;
//            }
//
//            totalSalary += salary;
//        }
//
//        double averageSalary = totalSalary / employees.size();
//
//        // ==========================================
//        // DISPLAY REPORT
//        // ==========================================
//
//        System.out.println("\n=========================================");
//        System.out.println("            EMPLOYEE REPORT");
//
//        System.out.println("=========================================");
//
//        // ------------------------------------------
//        // TOTAL & STATUS
//        // ------------------------------------------
//
//        System.out.println("Total Employees      : " + employees.size());
//
//        System.out.println("Active Employees     : " + active);
//
//        System.out.println("Inactive Employees   : " + inactive);
//
//        System.out.println("Suspended Employees  : " + suspended);
//
//        // ------------------------------------------
//        // DEPARTMENT-WISE
//        // ------------------------------------------
//
//        System.out.println("\n---------- Department-wise Count ----------");
//
//        for (Map.Entry<String, Integer> entry : departmentCount.entrySet()) {
//
//            System.out.println(entry.getKey() + " : " + entry.getValue());
//        }
//
//        // ------------------------------------------
//        // EMPLOYEE TYPE-WISE
//        // ------------------------------------------
//
//        System.out.println("\n---------- Employee Type-wise Count ----------");
//
//        for (Map.Entry<String, Integer> entry : employeeTypeCount.entrySet()) {
//
//            System.out.println(entry.getKey() + " : " + entry.getValue());
//        }
//
//        // ------------------------------------------
//        // SALARY REPORT
//        // ------------------------------------------
//
//        System.out.println("\n---------- Salary Report ----------");
//
//        System.out.println("Highest Salary : " + highestSalary);
//
//        System.out.println("Lowest Salary  : " + lowestSalary);
//
//        System.out.println("Average Salary : " + averageSalary);
//
//        System.out.println("=========================================");
//    }
//}

