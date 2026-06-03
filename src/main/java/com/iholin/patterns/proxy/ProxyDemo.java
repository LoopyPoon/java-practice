package com.iholin.patterns.proxy;

public class ProxyDemo {
    public static void main(String[] args) {
        Image image = new ImageProxy("photo.jpg");
        System.out.println("The proxy has been created, the disk has not been touched\n");

        image.display();
        image.display();
    }
}
