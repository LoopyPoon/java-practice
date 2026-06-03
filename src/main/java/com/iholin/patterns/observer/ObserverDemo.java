package com.iholin.patterns.observer;

public class ObserverDemo {
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();

        agency.subscribe(new EmailSubscriber("ivan@mail.ru"));
        agency.subscribe(new SmsSubscriber("+79999999999"));
        agency.subscribe(new EmailSubscriber("petr@mail.ru"));

        agency.publishNews("Java 25 is available now!!!");
        agency.publishNews("New Spring Boot 4 is announced");
    }
}
