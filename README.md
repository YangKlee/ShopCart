# E-Commerce Cart & Checkout Module

Simple Java implementation of an E-commerce Cart & Checkout module applying 4 GoF Design Patterns according to the design class diagram.

## Project Structure

```text
src/
└── com/ecommerce/
    ├── Main.java
    ├── composite/
    │   ├── CartItem.java            # Component
    │   ├── Product.java             # Leaf
    │   └── ProductCombo.java        # Composite
    ├── iterator/
    │   ├── CartIterator.java        # Iterator
    │   ├── CartCollection.java      # Aggregate
    │   ├── ShoppingCartIterator.java# ConcreteIterator
    │   └── ShoppingCart.java        # ConcreteAggregate
    ├── decorator/
    │   ├── ServiceDecorator.java    # Decorator
    │   ├── GiftWrapDecorator.java   # ConcreteDecorator (+20.000 VND)
    │   ├── InsuranceDecorator.java  # ConcreteDecorator (+50.000 VND)
    │   └── ExpressDeliveryDecorator.java # ConcreteDecorator (+30.000 VND)
    ├── strategy/
    │   ├── DiscountStrategy.java    # Strategy
    │   ├── NoDiscount.java          # ConcreteStrategy
    │   ├── PercentageDiscount.java  # ConcreteStrategy
    │   ├── FixedAmountDiscount.java # ConcreteStrategy
    │   └── Checkout.java            # Context
    └── util/
        └── CurrencyFormatter.java
```

## Compile & Run (PowerShell)

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
java "-Dstdout.encoding=UTF-8" -cp out com.ecommerce.Main
```
