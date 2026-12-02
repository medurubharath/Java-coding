package com.assignment12;

class Employee {

    private int employee_id;
    private String employee_name;
    private double employee_salary;

    Employee(double employee_salary) {
        this.employee_salary = employee_salary;
    }

    public int getEmployeeId() {
        return employee_id;
    }

    public void setEmployeeId(int employee_id) {
        this.employee_id = employee_id;
    }

    public String getEmployeeName() {
        return employee_name;
    }

    public void setEmployeeName(String employee_name) {
        this.employee_name = employee_name;
    }

    public String getEmployeeSalary() {
        return String.format("%.2f", employee_salary);
    }
}