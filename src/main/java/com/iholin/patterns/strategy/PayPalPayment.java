package com.iholin.patterns.strategy;

public class PayPalPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("PayPal payment: " + amount + " rub");
    }
}
