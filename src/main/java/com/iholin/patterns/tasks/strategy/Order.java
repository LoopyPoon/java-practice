package com.iholin.patterns.tasks.strategy;

public class Order {
    private DiscountStrategy strategy = new NoDiscount();

    public void setStrategy(DiscountStrategy strategy) {
        this.strategy = strategy;
    }
    public double getFinalPrice(double price) {
        return strategy.applyDiscount(price);
    }
}
