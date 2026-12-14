package com.emexo.refelection;

public class Employee {
    private int empId;
    public String empName;

    private void getEmpId() {
        System.out.println("private method: Employee ID: " + empId);
    }

    public String getEmpName(String lastName) {
        return  "public method:  firstname and lastName: " + empName + ":" + lastName;
    }
}
