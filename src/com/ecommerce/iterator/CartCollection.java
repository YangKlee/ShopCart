package com.ecommerce.iterator;

/**
 * GoF Role: Aggregate (Iterator Pattern).
 * Declares a factory method for creating a CartIterator.
 */
public interface CartCollection {

    CartIterator createIterator();
}
