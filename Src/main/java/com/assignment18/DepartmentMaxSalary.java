package com.assignment18;

import java.util.List;
import java.util.ArrayList;

public class DepartmentMaxSalary {
    public static void main(String[] args) {
        List<Employee> empList = EmployeeData.getEmployees();
        List<String> departments = new ArrayList<String>();
        for (Employee emp : empList) {
            if (!departments.contains(emp.depName)) {
                departments.add(emp.depName);
            }
        }

        for (String department : departments) {
            Employee max = null;
            for (Employee emp : empList) {
                if (emp.depName.equals(department)) {
                    if (max == null || emp.salary > max.salary) {
                        max = emp;
                    }
                }
            }
            if (max != null) {
                System.out.println(department + " : " + max.salary);
            }
        }
    }
}
