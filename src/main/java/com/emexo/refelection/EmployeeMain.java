package com.emexo.refelection;

import lombok.extern.log4j.Log4j2;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

@Log4j2
public class EmployeeMain {
    static void main() throws Exception {
        Employee employee = new Employee();

        Class employeeClass = employee.getClass();

        // accessing the private field empId
        Field empIdField = employeeClass.getDeclaredField("empId");
        empIdField.setAccessible(true); // allow access to private field
        empIdField.set(employee, 123); // set value of empId field
        log.info("Employee ID: " + empIdField.get(employee)); // get value of empId field

        // accessing the public field empName
        Field empNameField = employeeClass.getDeclaredField("empName");
        empNameField.set(employee, "John Doe"); // set value of empName field
        log.info("Employee Name: " + empNameField.get(employee)); // get value of empName field


        // accessing the private method getEmpI
        Method method = employeeClass.getDeclaredMethod("getEmpId");
        method.setAccessible(true); // allow access to private method
        method.invoke(employee); // invoke the private method

        //accessing the public method getEmpName
        Method method1 = employeeClass.getDeclaredMethod("getEmpName", String.class);
        String res = method1.invoke(employee, "Smith").toString(); // invoke the public method with parameter
        log.info("Employee Name: " + res);

        // examine the behavior of the class using reflection
        Field[] fields = employeeClass.getDeclaredFields();
        for(Field field : fields){
            log.info("field: " + field.getName());
        }

        Method[] methods = employeeClass.getDeclaredMethods();
        for(Method method2 : methods){
            log.info("method: " + method2.getName());
        }
    }
}
