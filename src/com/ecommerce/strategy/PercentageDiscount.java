package com.ecommerce.strategy;

/**
 * GoF Role: ConcreteStrategy (Strategy Pattern).
 * Applies a percentage-based discount on the order total.
 */
public class PercentageDiscount implements DiscountStrategy {

    private final int percent;

    public PercentageDiscount(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Discount percentage must be between 0 and 100");
        }
        this.percent = percent;
    }

    @Override
    public double calculateDiscount(double total) {
        return total <= 0 ? 0 : total * (percent / 100.0);
    }

    @Override
    public String getDescription() {
        return percent + "% discount";
    }
}
