package com.ecommerce.decorator;

import com.ecommerce.composite.CartItem;

/**
 * GoF Role: ConcreteDecorator (Decorator Pattern).
 * Adds breakage insurance service (+50.000 VND).
 */
public class InsuranceDecorator extends ServiceDecorator {

    private static final double FEE = 50_000;

    public InsuranceDecorator(CartItem wrapped) {
        super(wrapped);
    }

    @Override
    protected String getServiceName() {
        return "Breakage Insurance";
    }

    @Override
    protected double getServiceFee() {
        return FEE;
    }
}
