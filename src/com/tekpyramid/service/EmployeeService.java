package com.tekpyramid.service;

import com.tekpyramid.model.Employee;

import java.util.List;

public interface EmployeeService {

    boolean isStorageFull();
    int getEmployeeCount();

    List<Employee> getAllEmployees();

    Employee registerEmployee(
            String employeeName,
            int age,
            String gender,
            String email,
            String mobile,
            String department,
            String employeeType,
            double salary,
            String joiningDate,
            String employmentStatus
    );

    Employee findById(String employeeId);

    Employee findByEmail(String email);

    Employee findByMobile(String mobile);

    boolean searchByName(String name);

    boolean emailExists(String email);

    boolean mobileExists(String mobile);

    boolean updateEmail(
            Employee employee,
            String newEmail
    );

    boolean updateMobile(
            Employee employee,
            String newMobile
    );

    boolean updateDepartment(
            Employee employee,
            String newDepartment
    );

    boolean updateSalary(
            Employee employee,
            double newSalary
    );

    boolean updateStatus(
            Employee employee,
            String newStatus
    );

    boolean removeEmployee(String employeeId);
}