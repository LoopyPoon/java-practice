package com.iholin.patterns.strategy;

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Card payment: " + amount + " rub");
    }

}
