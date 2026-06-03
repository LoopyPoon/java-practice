package com.iholin.patterns.singleton;

public class Main {
    public static void main(String[] args) {
        ConfigManager configManager = ConfigManager.getInstance();

        String property = configManager.getProperty("db.url");
        System.out.println(property);

        String property2 = configManager.getProperty("api.key");
        System.out.println(property2);


        DatabasePool databasePool = DatabasePool.getInstance();
        DatabasePool databasePool2 = DatabasePool.getInstance();
    }
}
