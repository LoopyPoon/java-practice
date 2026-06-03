package com.iholin.patterns.factory;

class FactoryDemo {
    public static void main(String[] args) {
        Notification n1 = NotificationFactory.create("email");
        n1.send("Hi!");

        Notification n2 = NotificationFactory.create("sms");
        n2.send("Code: 1234");
    }
}