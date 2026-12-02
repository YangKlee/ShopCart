package com.ecommerce.strategy;

/**
 * GoF Role: Strategy (Strategy Pattern).
 * Defines a common contract for runtime-interchangeable discount calculation algorithms.
 */
public interface DiscountStrategy {

    double calculateDiscount(double total);

    String getDescription();
}
