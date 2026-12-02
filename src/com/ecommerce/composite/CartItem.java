package com.ecommerce.composite;

/**
 * GoF Role: Component (Composite Pattern) / Component (Decorator Pattern).
 * Unified interface for individual products, product combos, and decorated orders.
 */
public interface CartItem {

    String getName();

    double getPrice();

    void display(String indent);
}
