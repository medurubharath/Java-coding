package com.assignment11;

class Employee {

    double salary;

    Employee(double salary) {
        this.salary = salary;
    }

    double calculateSalary() {
        return salary;
    }
}

class Manager extends Employee {

    Manager(double salary) {
        super(salary);
    }

    @Override
    double calculateSalary() {
        return salary + 10000;
    }
}

class Programmer extends Employee {

    Programmer(double salary) {
        super(salary);
    }

    @Override
    double calculateSalary() {
        return salary + 5000;
    }

    public static void main(String[] args) {

        Manager manager = new Manager(60000);
        Programmer programmer = new Programmer(40000);

        System.out.println("Manager Salary: " + manager.calculateSalary());
        System.out.println("Programmer Salary: " + programmer.calculateSalary());
    }
}