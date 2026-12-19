package com.emexo.thread1.executor;

import com.emexo.thread.semaphore.Order;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Log4j2
public class OrderMain {
    static void main() {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        OrderTask orderTask1 = new OrderTask("123");
        OrderTask orderTask2 = new OrderTask("456");
        OrderTask orderTask3 = new OrderTask("789");
        OrderTask orderTask4 = new OrderTask("101");
        OrderTask orderTask5 = new OrderTask("111");
        OrderTask orderTask6 = new OrderTask("121");


        List<OrderTask> orderTaskList = new ArrayList<OrderTask>();
        orderTaskList.add(orderTask1);
        orderTaskList.add(orderTask2);
        orderTaskList.add(orderTask3);
        orderTaskList.add(orderTask4);
        orderTaskList.add(orderTask5);
        orderTaskList.add(orderTask6);

        List<Future<String>> futureList = new ArrayList<>();

       orderTaskList.forEach(orderTask -> {
          Future<String> future = executorService.submit(orderTask);
          futureList.add(future);
       });

        futureList.forEach(future -> {
            try {
                String result = future.get();
                log.info(result);
            } catch (InterruptedException | ExecutionException e) {
                log.error("Error processing order: " + e.getMessage());
            }
        });

        executorService.shutdown();
    }
}
