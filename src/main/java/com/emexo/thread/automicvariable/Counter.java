package com.emexo.thread.automicvariable;

import lombok.extern.log4j.Log4j2;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

@Log4j2
public class Counter {
    private AtomicInteger count = new AtomicInteger(0);

    public void increment() {
       count.incrementAndGet();
    }

    public void decrement() {
        count.decrementAndGet();
    }

    public int get() {
        return count.get();
    }
}