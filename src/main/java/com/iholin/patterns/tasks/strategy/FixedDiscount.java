package com.iholin.patterns.tasks.strategy;

public class FixedDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double price) {
        double fixedPrice = price - 100;
        if (fixedPrice < 0) {
            return 0;
        } else return fixedPrice;
    }
}
