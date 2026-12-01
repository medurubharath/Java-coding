package com.assignment9;

import java.time.LocalDate;
import java.time.Period;

public class Employee_Sal {

    private String name;
    private double salary;
    private LocalDate hireDate;

    public Employee_Sal(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public int calculateYearsOfService() {
        return Period.between(hireDate, LocalDate.now()).getYears();
    }

    public void displayEmployee() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Years of Service: " + calculateYearsOfService());
    }

    public static void main(String[] args) {

        Employee_Sal emp = new Employee_Sal("John", 60000,
                LocalDate.of(2020, 5, 15));

        emp.displayEmployee();
    }
}