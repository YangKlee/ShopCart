package com.ecommerce.iterator;

import com.ecommerce.composite.CartItem;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * GoF Role: ConcreteIterator (Iterator Pattern).
 * Traverses a snapshot of items inside a ShoppingCart.
 */
public class ShoppingCartIterator implements CartIterator {

    private final List<CartItem> items;
    private int position = 0;

    public ShoppingCartIterator(List<CartItem> items) {
        this.items = new ArrayList<>(Objects.requireNonNull(items, "Items list must not be null"));
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public CartItem next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more items in the shopping cart");
        }
        return items.get(position++);
    }
}
