package com.assignment18;

import java.util.List;
import java.util.ArrayList;

public class DepartmentEmployees {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        List<String> departments = new ArrayList<String>();
        for (Employee emp : empList) {
            if (!departments.contains(emp.depName)) {
                departments.add(emp.depName);
            }
        }

        for (String department : departments) {
            System.out.println(department + " Department:");
            for (Employee emp : empList) {
                if (emp.depName.equals(department)) {
                    System.out.println(emp);
                }
            }
        }
    }
}
