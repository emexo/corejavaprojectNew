package com.emexo.thread1.runnable;

import lombok.extern.log4j.Log4j2;

@Log4j2
public class OrderTaskWithRunnable {
    static void main() {
        Runnable runnable = () ->{
            log.info("OrderTask is running in thread: {}", Thread.currentThread().getName() + " started");

            try {
                Thread.sleep(9000); // Simulating a long-running task
            } catch (InterruptedException e) {
                log.error("Thread interrupted", e);
            }

            log.info("OrderTask is running in thread: {}", Thread.currentThread().getName() + " ended");

        };

        Thread thread = new Thread(runnable);
        thread.start();
    }
}
