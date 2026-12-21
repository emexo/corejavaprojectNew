package com.emexo.thread1.volatile1;

public class Employee {

    public static volatile Employee employee = null;

    private Employee(){}

    public static Employee getEmployee(){
        if(employee == null){
            synchronized(Employee.class){
                if(employee == null){
                    employee = new Employee();
                }
            }
        }
        return employee;
    }
}
