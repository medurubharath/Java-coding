package com.assignment13;

abstract class Employee {
    abstract double calculateSalary();
    abstract void displayInfo();
}

class Manager extends Employee {
    @Override
    double calculateSalary() {
        return 60000 + 10000;
    }

    @Override
    void displayInfo() {
        System.out.println("Role: Manager");
        System.out.println("Salary: " + calculateSalary());
    }
}

class Programmer extends Employee {
    @Override
    double calculateSalary() {
        return 40000 + 5000;
    }

    @Override
    void displayInfo() {
        System.out.println("Role: Programmer");
        System.out.println("Salary: " + calculateSalary());
    }
}

public class EmployeeMain {
    public static void main(String[] args) {
        Manager manager = new Manager();
        Programmer programmer = new Programmer();
        manager.displayInfo();
        programmer.displayInfo();
    }
}
