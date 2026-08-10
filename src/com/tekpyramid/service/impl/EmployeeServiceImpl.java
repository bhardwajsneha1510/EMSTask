package com.tekpyramid.service.impl;

import com.tekpyramid.model.Developer;
import com.tekpyramid.model.Employee;
import com.tekpyramid.service.EmployeeService;

import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    // Collection instead of Array
    private final List<Employee> employees = new ArrayList<>();

    private int idCounter = 1;

    @Override
    public boolean isStorageFull() {
        // ArrayList grows dynamically
        return false;
    }

    @Override
    public int getEmployeeCount() {
        return employees.size();
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employees;
    }


@Override
public Employee registerEmployee(String employeeName, int age, String gender,
                                 String email, String mobile,
                                 String department, String employeeType,
                                 double salary, String joiningDate,
                                 String employmentStatus) {

    String employeeId = String.format("EMP%03d", idCounter++);

    Employee employee = new Developer(
            employeeId,
            employeeName,
            age,
            gender,
            email,
            mobile,
            department,
            salary,
            joiningDate,
            employmentStatus
    );

    employees.add(employee);
    return employee;
}

    @Override
    public Employee findById(String employeeId) {

        for (int i = 0; i < employees.size(); i++) {
            Employee employee = employees.get(i);

            if (employee.getEmployeeId().equalsIgnoreCase(employeeId)) {
                return employee;
            }
        }

        return null;
    }

    @Override
    public Employee findByEmail(String email) {

        for (int i = 0; i < employees.size(); i++) {
            Employee employee = employees.get(i);

            if (employee.getEmail().equalsIgnoreCase(email)) {
                return employee;
            }
        }

        return null;
    }

    @Override
    public Employee findByMobile(String mobile) {

        for (int i = 0; i < employees.size(); i++) {
            Employee employee = employees.get(i);

            if (employee.getMobileNumber().equals(mobile)) {
                return employee;
            }
        }
        return null;
    }

    @Override
    public boolean searchByName(String name) {

        boolean found = false;

        for (int i = 0; i < employees.size(); i++) {
            Employee employee = employees.get(i);

            if (employee.getEmployeeName().equalsIgnoreCase(name)) {
                System.out.println(employee);
                found = true;
            }
        }
        return found;
    }

    @Override
    public boolean emailExists(String email) {
        return findByEmail(email) != null;
    }

    @Override
    public boolean mobileExists(String mobile) {
        return findByMobile(mobile) != null;
    }

    @Override
    public boolean updateEmail(Employee employee, String newEmail) {

        if (employee != null) {
            employee.setEmail(newEmail);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateMobile(Employee employee, String newMobile) {

        if (employee != null) {
            employee.setMobileNumber(newMobile);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateDepartment(Employee employee, String newDepartment) {

        if (employee != null) {
            employee.setDepartment(newDepartment);
            return true;
        }

        return false;
    }

    @Override
    public boolean updateSalary(Employee employee, double newSalary) {

        if (employee != null && newSalary > 0) {
            employee.setSalary(newSalary);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateStatus(Employee employee, String newStatus) {

        if (employee != null) {
            employee.setEmploymentStatus(newStatus);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeEmployee(String employeeId) {

        for (int i = 0; i < employees.size(); i++) {
            Employee employee = employees.get(i);

            if (employee.getEmployeeId().equalsIgnoreCase(employeeId)) {
                employees.remove(i);
                return true;
            }
        }
        return false;
    }
}