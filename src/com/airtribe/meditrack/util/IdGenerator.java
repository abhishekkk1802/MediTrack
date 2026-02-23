package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {

    private AtomicInteger counter;
    private static IdGenerator instance;

    private IdGenerator() {
        counter = new AtomicInteger(1000);
    }

    public static synchronized IdGenerator getInstance() {
        if (instance == null) {
            instance = new IdGenerator();
        }
        return instance;
    }

    public int nextId() {
        return counter.incrementAndGet();
    }
}
