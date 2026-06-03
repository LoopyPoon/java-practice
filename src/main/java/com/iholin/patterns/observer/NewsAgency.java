package com.iholin.patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class NewsAgency {
    private List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber sub) {
        subscribers.add(sub);
    }

    public void unsubscribe(Subscriber sub) {
        subscribers.remove(sub);
    }

    public void publishNews(String news) {
        System.out.println("\n News: " + news);
        for (Subscriber sub : subscribers) {
            sub.notify(news);
        }
    }
}
