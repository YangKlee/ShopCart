package com.ecommerce.decorator;

import com.ecommerce.composite.CartItem;
import com.ecommerce.util.CurrencyFormatter;

import java.util.Objects;

/**
 * GoF Role: Decorator (Decorator Pattern).
 * Wraps a CartItem (single product, combo, or another decorator) to add optional services dynamically.
 */
public abstract class ServiceDecorator implements CartItem {

    protected final CartItem wrapped;

    protected ServiceDecorator(CartItem wrapped) {
        this.wrapped = Objects.requireNonNull(wrapped, "Wrapped CartItem must not be null");
    }

    @Override
    public String getName() {
        return wrapped.getName() + " + " + getServiceName();
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + getServiceFee();
    }

    @Override
    public void display(String indent) {
        String safeIndent = indent == null ? "" : indent;
        wrapped.display(safeIndent);
        System.out.println(safeIndent + "+ Service: " + getServiceName() + " (+" + CurrencyFormatter.format(getServiceFee()) + ")");
    }

    protected abstract String getServiceName();

    protected abstract double getServiceFee();
}
