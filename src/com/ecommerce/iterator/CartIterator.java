package com.ecommerce.iterator;

import com.ecommerce.composite.CartItem;

/**
 * GoF Role: Iterator (Iterator Pattern).
 * Defines sequential traversal operations over cart items without exposing underlying storage.
 */
public interface CartIterator {

    boolean hasNext();

    CartItem next();
}
