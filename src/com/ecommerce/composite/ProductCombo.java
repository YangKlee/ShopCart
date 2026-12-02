package com.ecommerce.composite;

import com.ecommerce.util.CurrencyFormatter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * GoF Role: Composite (Composite Pattern).
 * Represents a bundle/combo containing individual products or nested combos.
 */
public class ProductCombo implements CartItem {

    private final String name;
    private final List<CartItem> items = new ArrayList<>();

    public ProductCombo(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Combo name must not be blank");
        }
        this.name = name;
    }

    public void addItem(CartItem item) {
        items.add(Objects.requireNonNull(item, "CartItem must not be null"));
    }

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    @Override
    public void display(String indent) {
        String safeIndent = indent == null ? "" : indent;
        System.out.println(safeIndent + "+ [Combo] " + name + " (" + CurrencyFormatter.format(getPrice()) + ")");
        for (CartItem item : items) {
            item.display(safeIndent + "  ");
        }
    }
}
