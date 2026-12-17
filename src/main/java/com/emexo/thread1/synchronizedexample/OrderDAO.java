package com.emexo.thread1.synchronizedexample;

public class OrderDAO {

    private int orderId;
    private String price;

    public  OrderDAO(int orderId, String price) {
        this.orderId = orderId;
        this.price = price;
    }

    public  void saveOrder() {
        synchronized (this) {
            System.out.println( Thread.currentThread().getName() + " is saving order with ID: " + orderId + " and price: " + price);
            // Simulate some processing time
            try {
                wait(6000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(Thread.currentThread().getName() + " has finished saving order.");
        }
    }
}
