package com.ecommerce.iterator;

import com.ecommerce.composite.CartItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * GoF Role: ConcreteAggregate (Iterator Pattern).
 * Manages cart items and exposes iteration via CartIterator without leaking internal collection structure.
 */
public class ShoppingCart implements CartCollection {

    private final List<CartItem> items = new ArrayList<>();

    public ShoppingCart() {
    }

    public void addItem(CartItem item) {
        items.add(Objects.requireNonNull(item, "CartItem must not be null"));
    }

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    @Override
    public CartIterator createIterator() {
        return new ShoppingCartIterator(items);
    }

    public double getTotalCost() {
        double total = 0;
        CartIterator iterator = createIterator();
        while (iterator.hasNext()) {
            total += iterator.next().getPrice();
        }
        return total;
    }
}
