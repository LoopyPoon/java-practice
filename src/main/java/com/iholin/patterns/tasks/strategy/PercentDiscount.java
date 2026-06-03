package com.iholin.patterns.tasks.strategy;

public class PercentDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double price) {
        return price * 0.9;
    }
}
