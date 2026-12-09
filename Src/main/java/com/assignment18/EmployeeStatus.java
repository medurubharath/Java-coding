package com.assignment18;

import java.util.List;

public class EmployeeStatus {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();

        String[] statuses = {"active", "inactive"};
        for (String status : statuses) {
            System.out.println(status + " employees:");
            for (Employee emp : empList) {
                if (emp.status.equals(status)) {
                    System.out.println(emp);
                }
            }
        }
    }
}
