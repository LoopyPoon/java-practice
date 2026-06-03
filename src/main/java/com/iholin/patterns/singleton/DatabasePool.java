package com.iholin.patterns.singleton;

public class DatabasePool {
    private static volatile DatabasePool instance;

    private DatabasePool() {
        System.out.println("Hard initialization...");
    }

    public static DatabasePool getInstance() {
        if (instance == null) {
            synchronized (DatabasePool.class) {
                if (instance == null) {
                    instance = new DatabasePool();
                }
            }
        }
        return instance;
    }
}
