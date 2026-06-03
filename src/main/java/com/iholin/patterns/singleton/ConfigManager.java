package com.iholin.patterns.singleton;

public class ConfigManager {

    private static final ConfigManager INSTANCE = new ConfigManager();

    private ConfigManager() {
        System.out.println("Create ConfigManager - only one time!");
    }

    public static ConfigManager getInstance() {
        return INSTANCE;
    }

    public String getProperty(String key) {
        return "value-of-" + key;
    }
}


