package com.iholin.patterns.proxy;

public class RealImage implements Image {
    private String filename;
    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Load from disk: " + filename);
    }

    public void display() {
        System.out.println("Showing: " + filename);
    }
}
