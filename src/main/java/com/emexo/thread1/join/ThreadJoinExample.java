package com.emexo.thread1.join;

import lombok.extern.log4j.Log4j2;

@Log4j2
public class ThreadJoinExample {
    static void main() throws InterruptedException {

        Runnable runnable = ()-> {
          log.info("Thread started");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            log.info("Thread ended");
        };

        Thread thread1 = new Thread(runnable);
        thread1.start();

        thread1.join();

        Thread thread2 = new Thread(runnable);
        thread2.start();
    }
}
