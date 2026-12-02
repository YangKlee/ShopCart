package com.ecommerce.composite;

import com.ecommerce.util.CurrencyFormatter;

/**
 * GoF Role: Leaf (Composite Pattern).
 * Represents a single product in the e-commerce catalog.
 */
public class Product implements CartItem {

    private final String name;
    private final double price;

    public Product(String name, double price) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name must not be blank");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Product price must not be negative");
        }
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void display(String indent) {
        String safeIndent = indent == null ? "" : indent;
        System.out.println(safeIndent + "- " + name + ": " + CurrencyFormatter.format(price));
    }
}
