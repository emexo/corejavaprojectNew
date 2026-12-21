package com.emexo.thread1.volatile1;

import lombok.extern.log4j.Log4j2;

@Log4j2
public class Main {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            Employee employee = Employee.getEmployee();
            log.info(employee.hashCode());
        };

        Thread thread1 = new Thread(runnable);
        thread1.start();

        Thread thread2 = new Thread(runnable);
        thread2.start();
    }
}
