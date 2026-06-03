package com.iholin.patterns.observer;

public class SmsSubscriber implements Subscriber {
    private String phone;

    public SmsSubscriber(String phone) {
        this.phone = phone;
    }

    @Override
    public void notify(String news) {
        System.out.println(phone + " received: " + news);
    }
}
