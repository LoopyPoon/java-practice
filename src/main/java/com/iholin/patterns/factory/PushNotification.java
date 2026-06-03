package com.iholin.patterns.factory;

class PushNotification implements Notification {
    public void send(String message) {
        System.out.println("Push: " + message);
    }
}