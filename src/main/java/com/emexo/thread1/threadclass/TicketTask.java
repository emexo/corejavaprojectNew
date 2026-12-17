package com.emexo.thread1.threadclass;

import lombok.extern.log4j.Log4j2;

@Log4j2
public class TicketTask extends Thread {

   private int ticketId;

   public TicketTask(int ticketId) {
         this.ticketId = ticketId;
   }

   @Override
   public void run() {
      log.info("TicketTask started for ticketId: {}", ticketId);
      // Simulate some work with the ticket
      try {
         Thread.sleep(1000); // Simulating processing time
      } catch (InterruptedException e) {
         log.error("Thread interrupted", e);
      }
      log.info("TicketTask completed for ticketId: {}", ticketId);
   }
}
