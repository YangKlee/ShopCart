package com.ecommerce.strategy;

/**
 * GoF Role: ConcreteStrategy (Strategy Pattern).
 * Default strategy applying no discount.
 */
public class NoDiscount implements DiscountStrategy {

    @Override
    public double calculateDiscount(double total) {
        return 0;
    }

    @Override
    public String getDescription() {
        return "No discount";
    }
}
