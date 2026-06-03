package com.iholin.patterns.tasks.strategy;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        order.setStrategy(new NoDiscount());
        System.out.println("Final price (No): " + order.getFinalPrice(1000));

        order.setStrategy(new PercentDiscount());
        System.out.println("Final price (Percent): " + order.getFinalPrice(1000));

        order.setStrategy(new FixedDiscount());
        System.out.println("Final price (Fixed): " + order.getFinalPrice(1000));

        // Проверка граничного условия (цена меньше 100р при фиксированной скидке)
        order.setStrategy(new FixedDiscount());
        System.out.println("Final price (Fixed < 100): " + order.getFinalPrice(90)); // Выведет 0.0
    }
}
