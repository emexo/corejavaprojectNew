package com.emexo.thread1.synchronizedexample;

import lombok.extern.log4j.Log4j2;

@Log4j2
public class OrderMain {
    public static void main(String[] args) {

        OrderDAO order1 = new OrderDAO(1, "100");

        Thread thread1 = new Thread(() -> {
            log.info("Thread 1 is trying to save order");
            order1.saveOrder();
            log.info("Thread 1 has finished saving order");
        });
        Thread thread2 = new Thread(() -> {
            log.info("Thread 2 is trying to save order");
            order1.saveOrder();
            log.info("Thread 2 has finished saving order");
        });
        Thread thread3 = new Thread(() -> {
            log.info("Thread 3 is trying to save order");
            order1.saveOrder();
            log.info("Thread 3 has finished saving order");
        });

        thread1.start();
        thread2.start();
        thread3.start();
    }
}
