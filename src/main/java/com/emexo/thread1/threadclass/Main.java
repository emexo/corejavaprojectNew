package com.emexo.thread1.threadclass;

public class Main {
    static void main() {

        TicketTask task1 = new TicketTask(1);
        TicketTask task2 = new TicketTask(2);
        TicketTask task3 = new TicketTask(3);
        task1.start();
        task2.start();
        task3.start();
    }
}
