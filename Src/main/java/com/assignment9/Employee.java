package com.assignment9;

public class Employee {

    private String name;
    private String jobTitle;
    private double salary;

    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    public double calculateSalary() {
        return salary * 12;
    }

    public void updateSalary(double percentage) {
        salary = salary + (salary * percentage / 100);
    }

    public void displayEmployee() {
        System.out.println("Name: " + name);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Monthly Salary: " + salary);
        System.out.println("Annual Salary: " + calculateSalary());
    }

    public static void main(String[] args) {

        Employee emp = new Employee("John", "Software Engineer", 5000);

        System.out.println("Before Salary Update:");
        emp.displayEmployee();

        emp.updateSalary(10);

        System.out.println("\nAfter Salary Update:");
        emp.displayEmployee();
    }
}