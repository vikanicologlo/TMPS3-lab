# ☕ Coffee Shop — Behavioral Design Patterns

This project implements three behavioral design patterns that extend the coffee system's functionality without changing existing classes.

## Implemented Behavioral Patterns

- Strategy
  - Purpose: choose the payment method at runtime.
  - Location: `src/utilities/behaviors/payment/`
    - `PaymentStrategy` — payment strategy interface
    - `CardPayment` — card payment
    - `CashPayment` — cash payment
  - Integration: `src/utilities/PaymentProcessor.java` — selects strategy via `ConsoleUI.askPaymentMethod()` and executes `strategy.pay(amount)`.

- Command
  - Purpose: queue operations (add order, brew coffee) for execution.
  - Location: `src/utilities/behaviors/command/`
    - `OrderCommand` — base command interface
    - `AddOrderCommand` — adds an order to `OrderManager`
    - `BrewCoffeeCommand` — calls `coffee.brew()`
    - `OrderInvoker` — command queue and execution (`runAll()`)
  - Integration: `src/utilities/CoffeeShopFacade.java` — builds commands for each item and runs them via `invoker.runAll()`.

- Observer
  - Purpose: notify subscribers about order events (added, brewed).
  - Location: `src/utilities/behaviors/observer/`
    - `OrderListener` — observer interface
    - `OrderEventPublisher` — event publisher (subscribe/unsubscribe/notify)
    - Subscriber: `src/utilities/CoffeeLogger.java` — implements `OrderListener` and logs events
  - Integration: `src/utilities/CoffeeShopFacade.java` — sends notifications via `notifyOrderAdded(...)` and `notifyOrderBrewed(...)`.

## Interaction Overview
- The user places orders through the facade `CoffeeShopFacade`.
- Payment method (card/cash) is selected in `PaymentProcessor` using the Strategy pattern.
- For every order, commands (add, brew) are created and executed in batch via `OrderInvoker`.
- Order add and brew events are published via `OrderEventPublisher`, and `CoffeeLogger` logs them.

## Key Files
- `src/utilities/PaymentProcessor.java` — selects payment strategy and adapts legacy price
- `src/utilities/CoffeeShopFacade.java` — shop workflow, commands, events
- `src/utilities/CoffeeLogger.java` — event logging
