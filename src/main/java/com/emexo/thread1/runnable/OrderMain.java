package com.emexo.thread1.runnable;

import lombok.extern.java.Log;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class OrderMain {
    static void main() {
        log.info("OrderMain is running in thread: {}", Thread.currentThread().getName() + " started");

        OrderTask task = new OrderTask();
        Thread thread = new Thread(task);
        thread.setPriority(Thread.MAX_PRIORITY);
        thread.setName("OrderTask-1");
        thread.start();

        OrderTask task2 = new OrderTask();
        Thread thread2 = new Thread(task2);
        thread2.setPriority(Thread.MIN_PRIORITY);
        thread2.setName("OrderTask-2");
        thread2.start();

        log.info("OrderMain is running in thread: {}", Thread.currentThread().getName() + " ended");
    }
}
