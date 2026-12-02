package com.ecommerce.decorator;

import com.ecommerce.composite.CartItem;

/**
 * GoF Role: ConcreteDecorator (Decorator Pattern).
 * Adds gift wrapping service (+20.000 VND).
 */
public class GiftWrapDecorator extends ServiceDecorator {

    private static final double FEE = 20_000;

    public GiftWrapDecorator(CartItem wrapped) {
        super(wrapped);
    }

    @Override
    protected String getServiceName() {
        return "Gift Wrap";
    }

    @Override
    protected double getServiceFee() {
        return FEE;
    }
}
