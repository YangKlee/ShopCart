package com.ecommerce.strategy;

import com.ecommerce.composite.CartItem;

import java.util.Objects;

/**
 * GoF Role: Context (Strategy Pattern).
 * Calculates final payable amount for an order using a swappable DiscountStrategy.
 */
public class Checkout {

    private DiscountStrategy strategy = new NoDiscount();

    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "DiscountStrategy must not be null");
    }

    public DiscountStrategy getDiscountStrategy() {
        return strategy;
    }

    public double payable(CartItem order) {
        Objects.requireNonNull(order, "Order must not be null");
        double total = order.getPrice();
        double discount = strategy.calculateDiscount(total);
        return Math.max(0, total - discount);
    }
}
