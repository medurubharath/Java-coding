package com.assignment18;

import java.util.List;
import java.util.ArrayList;

public class DepartmentTotalSalary {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        List<String> departments = new ArrayList<String>();
        for (Employee emp : empList) {
            if (!departments.contains(emp.depName)) {
                departments.add(emp.depName);
            }
        }

        for (String department : departments) {
            double total = 0;
            for (Employee emp : empList) {
                if (emp.depName.equals(department)) {
                    total += emp.salary;
                }
            }
            System.out.println(department + " : " + total);
        }
    }
}
