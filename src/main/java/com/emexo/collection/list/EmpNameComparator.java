package com.emexo.collection.list;

import java.util.Comparator;

public class EmpNameComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee employee1, Employee employee2) {
        return employee1.getEmpName().compareTo(employee2.getEmpName());
    }
}
