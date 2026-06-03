package com.iholin.patterns.observer;

public class EmailSubscriber implements Subscriber {

    private String email;

    public EmailSubscriber(String email) {
        this.email = email;
    }

    @Override
    public void notify(String news) {
        System.out.println(email + " received: " + news);
    }
}
