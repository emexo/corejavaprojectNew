package com.emexo.thread1.executor;

import java.util.concurrent.Callable;

public class OrderTask implements Callable<String> {
    private String orderId;

    public OrderTask(String orderId) {
        this.orderId = orderId;
    }

    @Override
    public String call() throws Exception {
        // Simulate processing the order
        Thread.sleep(9000); // Simulating a delay of 2 seconds
        return "Order " + orderId + " processed successfully.";
    }
}
