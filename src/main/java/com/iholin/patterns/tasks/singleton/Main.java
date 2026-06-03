package com.iholin.patterns.tasks.singleton;

public class Main {
    public static void main(String[] args) {

        VisitCounter visitCounter = VisitCounter.getInstance();
        VisitCounter visitCounter2 = VisitCounter.getInstance();

        if (visitCounter == visitCounter2) {
            System.out.println("This is the same objects!");
        }

        visitCounter.visit();
        visitCounter.visit();
        visitCounter.visit();
        visitCounter.visit();
        visitCounter.visit();

        int countVisit1 = visitCounter.getCount();

        System.out.println("Count of visit: " + countVisit1);

        visitCounter2.visit();
        visitCounter2.visit();
        visitCounter2.visit();
        visitCounter2.visit();
        visitCounter2.visit();

        int countVisit2 = visitCounter2.getCount();

        System.out.println("Count of visit: " + countVisit2);

    }
}
