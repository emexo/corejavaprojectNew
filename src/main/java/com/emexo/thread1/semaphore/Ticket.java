package com.emexo.thread1.semaphore;

import lombok.extern.log4j.Log4j2;

import java.util.concurrent.Semaphore;

@Log4j2
public class Ticket {
    Semaphore semaphore = new Semaphore(3);

    public static void main(String[] args) {
        Ticket ticket = new Ticket();
        Runnable runnable = () -> {
            ticket.getTicket();
        };

        Thread t1 = new Thread(runnable);
        Thread t2 = new Thread(runnable);
        Thread t3 = new Thread(runnable);
        Thread t4 = new Thread(runnable);
        Thread t5 = new Thread(runnable);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }

    public void getTicket() {
        try {
            semaphore.acquire();
            log.info(Thread.currentThread().getName() + " got a ticket");
            Thread.sleep(9000); // Simulate time taken to use the ticket
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            semaphore.release();
        }
    }
}
