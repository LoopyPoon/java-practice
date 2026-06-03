package com.iholin.patterns.tasks.singleton;

import java.util.concurrent.atomic.AtomicInteger;

public class VisitCounter {
    private static final VisitCounter INSTANCE = new VisitCounter();
    private final AtomicInteger count = new AtomicInteger(0);

    private VisitCounter() {}

    public static VisitCounter getInstance() {
        return INSTANCE;
    }

    public void visit() {
        count.incrementAndGet();
    }

    public int getCount() {
        return count.get();
    }
}
