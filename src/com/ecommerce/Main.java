package com.ecommerce;

import com.ecommerce.composite.CartItem;
import com.ecommerce.composite.Product;
import com.ecommerce.composite.ProductCombo;
import com.ecommerce.decorator.ExpressDeliveryDecorator;
import com.ecommerce.decorator.GiftWrapDecorator;
import com.ecommerce.iterator.CartIterator;
import com.ecommerce.iterator.ShoppingCart;
import com.ecommerce.strategy.Checkout;
import com.ecommerce.strategy.DiscountStrategy;
import com.ecommerce.strategy.FixedAmountDiscount;
import com.ecommerce.strategy.PercentageDiscount;
import com.ecommerce.util.CurrencyFormatter;

/**
 * Simulation entry point demonstrating Composite, Iterator, Decorator, and Strategy patterns.
 */
public class Main {

    public static void main(String[] args) {
        // 1. Create 2 individual products
        CartItem book = new Product("Design Patterns Book", 300_000);
        CartItem pen = new Product("Signature Pen", 50_000);

        // 2. Create 1 Student Combo containing Headphones and Mouse
        ProductCombo studentCombo = new ProductCombo("Student Combo");
        studentCombo.addItem(new Product("Headphones", 400_000));
        studentCombo.addItem(new Product("Mouse", 200_000));

        // 3. Add all items to cart and traverse via Iterator to print details and original total
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(book);
        cart.addItem(pen);
        cart.addItem(studentCombo);

        System.out.println("=== CART DETAILS (ITERATOR + COMPOSITE) ===");
        ProductCombo orderBase = new ProductCombo("Order");
        CartIterator iterator = cart.createIterator();
        while (iterator.hasNext()) {
            CartItem item = iterator.next();
            item.display("");
            orderBase.addItem(item);
        }
        System.out.println("Original total: " + CurrencyFormatter.format(cart.getTotalCost()));

        // 4. Wrap order with Gift Wrap (+20.000 VND) and Express Delivery (+30.000 VND) decorators
        CartItem decoratedOrder = new ExpressDeliveryDecorator(new GiftWrapDecorator(orderBase));

        System.out.println("\n=== ORDER WITH ADDITIONAL SERVICES (DECORATOR) ===");
        decoratedOrder.display("");
        System.out.println("Total after services: " + CurrencyFormatter.format(decoratedOrder.getPrice()));

        // 5. Apply 10% discount strategy, then switch at runtime to 150.000 VND fixed discount
        Checkout checkout = new Checkout();

        System.out.println("\n=== CHECKOUT - STRATEGY 1 (STRATEGY) ===");
        checkout.setDiscountStrategy(new PercentageDiscount(10));
        printCheckoutSummary(checkout, decoratedOrder);

        System.out.println("\n=== CHECKOUT - STRATEGY 2 (RUNTIME SWITCH) ===");
        checkout.setDiscountStrategy(new FixedAmountDiscount(150_000, 500_000));
        printCheckoutSummary(checkout, decoratedOrder);
    }

    private static void printCheckoutSummary(Checkout checkout, CartItem order) {
        DiscountStrategy strategy = checkout.getDiscountStrategy();
        double subtotal = order.getPrice();
        double discount = strategy.calculateDiscount(subtotal);
        double payable = checkout.payable(order);

        System.out.println("Applied policy : " + strategy.getDescription());
        System.out.println("Discount       : -" + CurrencyFormatter.format(discount));
        System.out.println("Final payable  : " + CurrencyFormatter.format(payable));
    }
}
