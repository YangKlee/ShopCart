package com.ecommerce.decorator;

import com.ecommerce.composite.CartItem;

/**
 * GoF Role: ConcreteDecorator (Decorator Pattern).
 * Adds express delivery service (+30.000 VND).
 */
public class ExpressDeliveryDecorator extends ServiceDecorator {

    private static final double FEE = 30_000;

    public ExpressDeliveryDecorator(CartItem wrapped) {
        super(wrapped);
    }

    @Override
    protected String getServiceName() {
        return "Express Delivery";
    }

    @Override
    protected double getServiceFee() {
        return FEE;
    }
}
