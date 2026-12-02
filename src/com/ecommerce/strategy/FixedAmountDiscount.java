package com.ecommerce.strategy;

import com.ecommerce.util.CurrencyFormatter;

/**
 * GoF Role: ConcreteStrategy (Strategy Pattern).
 * Deducts a fixed amount when the order meets the minimum threshold.
 */
public class FixedAmountDiscount implements DiscountStrategy {

    private final double amount;
    private final double minOrder;

    public FixedAmountDiscount(double amount, double minOrder) {
        if (amount < 0) {
            throw new IllegalArgumentException("Discount amount must not be negative");
        }
        if (minOrder < 0) {
            throw new IllegalArgumentException("Minimum order value must not be negative");
        }
        this.amount = amount;
        this.minOrder = minOrder;
    }

    @Override
    public double calculateDiscount(double total) {
        return total >= minOrder ? Math.min(amount, total) : 0;
    }

    @Override
    public String getDescription() {
        return "Fixed discount " + CurrencyFormatter.format(amount)
                + " (min order " + CurrencyFormatter.format(minOrder) + ")";
    }
}
