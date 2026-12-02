package com.assignment10;

class CompanyEmployee {

    String name;
    String address;
    double salary;
    String jobTitle;

    CompanyEmployee(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    double calculateBonus() {
        return 0;
    }

    void generatePerformanceReport() {
        System.out.println(name + " is performing well");
    }

    void manageProject() {
        System.out.println(name + " is working on a project");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Salary: " + salary);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Bonus: " + calculateBonus());
    }
}

class Manager extends CompanyEmployee {

    Manager(String name, String address, double salary, String jobTitle) {
        super(name, address, salary, jobTitle);
    }

    @Override
    double calculateBonus() {
        return salary * 0.15;
    }

    @Override
    void generatePerformanceReport() {
        System.out.println(name + " is managing the team effectively");
    }

    @Override
    void manageProject() {
        System.out.println(name + " is managing the project");
    }
}

class Developer extends CompanyEmployee {

    Developer(String name, String address, double salary, String jobTitle) {
        super(name, address, salary, jobTitle);
    }

    @Override
    double calculateBonus() {
        return salary * 0.10;
    }

    @Override
    void generatePerformanceReport() {
        System.out.println(name + " is developing applications effectively");
    }

    @Override
    void manageProject() {
        System.out.println(name + " is developing project features");
    }
}

class Programmer extends CompanyEmployee {

    Programmer(String name, String address, double salary, String jobTitle) {
        super(name, address, salary, jobTitle);
    }

    @Override
    double calculateBonus() {
        return salary * 0.05;
    }

    @Override
    void generatePerformanceReport() {
        System.out.println(name + " is writing quality code");
    }

    @Override
    void manageProject() {
        System.out.println(name + " is implementing project requirements");
    }

    public static void main(String[] args) {

        Manager manager = new Manager("John", "Texas", 90000, "Manager");

        Developer developer = new Developer("David", "California", 80000, "Developer");

        Programmer programmer = new Programmer("James", "Florida", 60000, "Programmer");

        manager.display();
        manager.generatePerformanceReport();
        manager.manageProject();

        System.out.println();

        developer.display();
        developer.generatePerformanceReport();
        developer.manageProject();

        System.out.println();

        programmer.display();
        programmer.generatePerformanceReport();
        programmer.manageProject();
    }
}