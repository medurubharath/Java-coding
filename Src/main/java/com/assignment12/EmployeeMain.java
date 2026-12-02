package com.assignment12;

public class EmployeeMain {

    public static void main(String[] args) {

        Employee employee = new Employee(50000);

        employee.setEmployeeId(101);
        employee.setEmployeeName("Ravi");

        System.out.println("Employee ID: " + employee.getEmployeeId());
        System.out.println("Employee Name: " + employee.getEmployeeName());
        System.out.println("Employee Salary: " + employee.getEmployeeSalary());
    }
}