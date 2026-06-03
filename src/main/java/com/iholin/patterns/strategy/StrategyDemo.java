package com.iholin.patterns.strategy;

public class StrategyDemo {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.setStrategy(new CreditCardPayment());
        cart.checkout(1000);

        cart.setStrategy(new PayPalPayment());
        cart.checkout(2500);
    }
}
