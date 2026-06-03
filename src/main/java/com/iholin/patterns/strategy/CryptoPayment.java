package com.iholin.patterns.strategy;

public class CryptoPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Crypto payment: " + amount + " rub");
    }
}
