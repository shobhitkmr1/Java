# System Designs — Package 14: Design Patterns & Concurrency (`programs/designpatterns/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module implements **10 classic object-oriented design patterns and thread-safe concurrency primitives**: GoF creational, structural, and behavioral patterns plus an explicit order lifecycle state machine and an injectable-clock Token Bucket rate limiter.

```mermaid
flowchart TB
    DP["designpatterns Package"] --> Creational["Creational: 131. ThreadSafeSingleton / 132. PizzaBuilder / 133. NotificationFactory"]
    DP --> Structural["Structural: 136. CoffeeDecorator / 137. PaymentAdapter"]
    DP --> Behavioral["Behavioral: 134. PricingStrategy / 135. EventObserver / 138. CommandHistory"]
    DP --> StateConcurrency["State & Rate Limiting: 139. OrderStateMachine / 140. TokenBucketRateLimiter"]
```

## Package Index

| # | Class | Core Pattern | Key Collaboration / Safety Feature | Source |
|---|-------|--------------|------------------------------------|--------|
| 131 | [`ThreadSafeSingleton`](#131-threadsafesingleton) | Initialization-on-demand holder | Lock-free lazy init + `AtomicLong` | [`ThreadSafeSingleton.java`](../../programs/designpatterns/ThreadSafeSingleton.java) |
| 132 | [`PizzaBuilder`](#132-pizzabuilder) | Immutable fluent `Builder` | Unmodifiable `toppings` list + guards | [`PizzaBuilder.java`](../../programs/designpatterns/PizzaBuilder.java) |
| 133 | [`NotificationFactory`](#133-notificationfactory) | Static Factory + switch expression | Exhaustive `Channel` lambda dispatch | [`NotificationFactory.java`](../../programs/designpatterns/NotificationFactory.java) |
| 134 | [`PricingStrategy`](#134-pricingstrategy) | Functional `DiscountPolicy` Strategy | `BigDecimal` scale 2 + `HALF_UP` | [`PricingStrategy.java`](../../programs/designpatterns/PricingStrategy.java) |
| 135 | [`EventObserver`](#135-eventobserver) | Topic Pub-Sub Event Bus | Defensive snapshot iteration | [`EventObserver.java`](../../programs/designpatterns/EventObserver.java) |
| 136 | [`CoffeeDecorator`](#136-coffeedecorator) | Transparent Component Wrapper | Recursive `Beverage` composition | [`CoffeeDecorator.java`](../../programs/designpatterns/CoffeeDecorator.java) |
| 137 | [`PaymentAdapter`](#137-paymentadapter) | Class Adapter (`dollars -> cents`) | `Math.round` bridge to `LegacyGateway` | [`PaymentAdapter.java`](../../programs/designpatterns/PaymentAdapter.java) |
| 138 | [`CommandHistory`](#138-commandhistory) | Reversible Command + Dual Stacks | Redo stack cleared on fresh execute | [`CommandHistory.java`](../../programs/designpatterns/CommandHistory.java) |
| 139 | [`OrderStateMachine`](#139-orderstatemachine) | Guarded Finite State Machine | Explicit allowed state transitions | [`OrderStateMachine.java`](../../programs/designpatterns/OrderStateMachine.java) |
| 140 | [`TokenBucketRateLimiter`](#140-tokenbucketratelimiter) | Synchronized Token Bucket | Injectable `LongSupplier nanoClock` | [`TokenBucketRateLimiter.java`](../../programs/designpatterns/TokenBucketRateLimiter.java) |

---

### 131. ThreadSafeSingleton

- **Source**: [`ThreadSafeSingleton.java`](../../programs/designpatterns/ThreadSafeSingleton.java)
- **Architecture & Responsibility**: Lazy thread-safe singleton vending monotonically increasing IDs via `AtomicLong`.
- **API Contract**:
  - `public static ThreadSafeSingleton getInstance()`
  - `public long nextId()`
- **Algorithm & Design Trade-offs**: Leverages the JVM class-initialization lock via nested `private static final class Holder { private static final ThreadSafeSingleton INSTANCE = ...; }`, achieving thread safety and lazy loading with zero synchronized read overhead compared to `synchronized getInstance()` or double-checked locking.
- **Complexity**: `O(1)` lock-free `getInstance()` and wait-free CAS `nextId()`.
- **Invariants & Failure Guards**: `private` constructor prevents external instantiation; `requestCounter` stays atomic under concurrency.
- **Verification**: Covered in `Batch2Test.testDesignPatterns()` (identity check `==`).

### 132. PizzaBuilder

- **Source**: [`PizzaBuilder.java`](../../programs/designpatterns/PizzaBuilder.java)
- **Architecture & Responsibility**: Constructs immutable, domain-validated `PizzaBuilder` instances cleanly without telescoping constructors.
- **API Contract**:
  - `public enum Size { SMALL, MEDIUM, LARGE }`
  - `Builder(Size)` with `.crust(String)`, `.extraCheese(boolean)`, `.addTopping(String)`, `.build()`
  - Getters `getSize()`, `getCrust()`, `hasExtraCheese()`, `getToppings()`
- **Algorithm & Design Trade-offs**: Defaults `crust` to `"Classic"`, trims strings, ignores null/blank toppings, and defensively copies into `Collections.unmodifiableList(...)` during construction so post-build `Builder` reuse cannot mutate built pizzas.
- **Complexity**: `O(T)` build and defensive list copy (`T` toppings); `O(1)` getters.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `Size == null` or `crust` is null/blank.
- **Verification**: Covered in `Batch2Test.testDesignPatterns()`.

### 133. NotificationFactory

- **Source**: [`NotificationFactory.java`](../../programs/designpatterns/NotificationFactory.java)
- **Architecture & Responsibility**: Encapsulates channel selection (`EMAIL`, `SMS`, `PUSH`) behind a unified `Notifier` functional interface.
- **API Contract**:
  - `public enum Channel { EMAIL, SMS, PUSH }`
  - `public interface Notifier { String send(String recipient, String message); }`
  - `public static Notifier create(Channel channel)`
- **Algorithm & Design Trade-offs**: Uses exhaustive JDK 17 `switch` expression returning lambda implementations of `Notifier`, decoupling callers from per-channel formatting or transport instantiation.
- **Complexity**: `O(1)` factory dispatch.
- **Invariants & Failure Guards**: `create(null)` throws `IllegalArgumentException`.
- **Verification**: Covered in `Batch2Test.testDesignPatterns()`.

### 134. PricingStrategy

- **Source**: [`PricingStrategy.java`](../../programs/designpatterns/PricingStrategy.java)
- **Architecture & Responsibility**: Decouples checkout calculation from interchangeable monetary discount policies.
- **API Contract**:
  - `@FunctionalInterface public interface DiscountPolicy { BigDecimal apply(BigDecimal amount); }`
  - `noDiscount()`, `percentageDiscount(int)`, `flatDiscount(BigDecimal)`, `checkout(BigDecimal, DiscountPolicy)`
- **Algorithm & Design Trade-offs**: Uses `BigDecimal` arithmetic with `RoundingMode.HALF_UP` scale `2` (never IEEE floats), clamps flat discounts at `BigDecimal.ZERO`, and keeps policies composable as pure lambdas.
- **Complexity**: `O(1)` arithmetic calculation.
- **Invariants & Failure Guards**: Rejects `percent` outside `[0, 100]`, negative/null `deduction`, negative/null `subtotal`, or null `policy` with `IllegalArgumentException`.
- **Verification**: Covered in `Batch2Test.testDesignPatterns()`.

### 135. EventObserver

- **Source**: [`EventObserver.java`](../../programs/designpatterns/EventObserver.java)
- **Architecture & Responsibility**: Synchronous in-memory topic publish-subscribe broker.
- **API Contract**:
  - `public void subscribe(String topic, Consumer<String> listener)`
  - `public void unsubscribe(String topic, Consumer<String> listener)`
  - `public int publish(String topic, String payload)`
- **Algorithm & Design Trade-offs**: Snapshots subscribers (`new ArrayList<>(list)`) during `publish` so callbacks that invoke `subscribe` or `unsubscribe` inside handlers never throw `ConcurrentModificationException`.
- **Complexity**: `O(1)` subscribe; `O(L)` unsubscribe and publish (`L` = listeners on topic).
- **Invariants & Failure Guards**: Rejects null/blank `topic` or null `listener` on `subscribe` via `IllegalArgumentException`; missing/empty topics return `0` delivered count on `publish`.
- **Verification**: Covered in `Batch2Test.testDesignPatterns()`.

### 136. CoffeeDecorator

- **Source**: [`CoffeeDecorator.java`](../../programs/designpatterns/CoffeeDecorator.java)
- **Architecture & Responsibility**: Dynamically stacks composable add-on modifiers (`Milk`, `Caramel`) atop `Beverage` (`Espresso`) without subclass explosion.

```mermaid
classDiagram
    class Beverage {
        <<interface>>
        +description() String
        +cost() double
    }
    class Espresso {
        +description() String
        +cost() double
    }
    class AddOnDecorator {
        <<abstract>>
        #Beverage base
    }
    Beverage <|.. Espresso
    Beverage <|.. AddOnDecorator
    AddOnDecorator o-- Beverage
    AddOnDecorator <|-- Milk
    AddOnDecorator <|-- Caramel
```

- **API Contract**: `Beverage`, `Espresso`, `AddOnDecorator`, `Milk`, `Caramel`
- **Algorithm & Design Trade-offs**: Evaluates wrapped costs/descriptions recursively through `base` instead of combinatorial `EspressoWithMilkAndCaramel` classes.
- **Complexity**: `O(D)` call depth across `D` decorator layers.
- **Invariants & Failure Guards**: `AddOnDecorator` enforces non-null wrapped `base` via `IllegalArgumentException`.
- **Verification**: Covered in `Batch2Test.testDesignPatterns()` (`3.95`).

### 137. PaymentAdapter

- **Source**: [`PaymentAdapter.java`](../../programs/designpatterns/PaymentAdapter.java)
- **Architecture & Responsibility**: Wraps an incompatible legacy integer-cents payment API under a modern floating-dollar interface.
- **API Contract**:
  - `PaymentProcessor { String pay(String customerId, double dollars); }`
  - `LegacyGateway { public String chargeInCents(String account, long cents); }`
  - `LegacyPaymentAdapter(LegacyGateway)`
- **Algorithm & Design Trade-offs**: Object-composition adapter validates amount positivity before converting via `Math.round(dollars * 100.0)` and delegating to `LegacyGateway.chargeInCents`.
- **Complexity**: `O(1)` delegation overhead.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `gateway == null` or `dollars <= 0`.
- **Verification**: Covered in `Batch2Test.testDesignPatterns()` (`"LEGACY_OK:C1:1999c"`).

### 138. CommandHistory

- **Source**: [`CommandHistory.java`](../../programs/designpatterns/CommandHistory.java)
- **Architecture & Responsibility**: Implements reversible text edits with full multi-step Undo/Redo state management.
- **API Contract**:
  - `Command { void execute(); void undo(); }`, `TextBuffer`, `AppendCommand(TextBuffer, String)`
  - `public void execute(Command cmd)`, `public boolean undo()`, `public boolean redo()`
- **Algorithm & Design Trade-offs**: Separates execution state into dual `ArrayDeque<Command>` stacks (`undoStack`, `redoStack`). Any fresh `execute` explicitly executes `redoStack.clear()` so chronological branch history never becomes inconsistent.
- **Complexity**: `O(1)` command push/pop overhead (plus command payload work such as `text.length()`).
- **Invariants & Failure Guards**: Empty `undo()` or `redo()` calls return `false` safely rather than throwing `NoSuchElementException`. `TextBuffer.deleteLast` clamps `Math.max(0, length - count)`.
- **Verification**: Covered in `Batch2Test.testDesignPatterns()`.

### 139. OrderStateMachine

- **Source**: [`OrderStateMachine.java`](../../programs/designpatterns/OrderStateMachine.java)
- **Architecture & Responsibility**: Enforces an explicit Finite State Machine for e-commerce order transitions (`NEW -> PAID -> SHIPPED -> DELIVERED` or early `CANCELLED`).

```mermaid
stateDiagram-v2
    [*] --> NEW
    NEW --> PAID : pay()
    NEW --> CANCELLED : cancel()
    PAID --> SHIPPED : ship()
    PAID --> CANCELLED : cancel()
    SHIPPED --> DELIVERED : deliver()
    DELIVERED --> [*]
    CANCELLED --> [*]
```

- **API Contract**:
  - `public enum Status { NEW, PAID, SHIPPED, DELIVERED, CANCELLED }`
  - `getStatus()`, `pay()`, `ship()`, `deliver()`, `cancel()`
- **Algorithm & Design Trade-offs**: Encapsulates `Status status` privately so invalid lifecycle jumps (e.g., cancelling an already-shipped/delivered/cancelled order, or skipping payment) fail fast instead of corrupting order state.
- **Complexity**: `O(1)` transition checks.
- **Invariants & Failure Guards**: Throws descriptive `IllegalStateException` naming current state on every disallowed transition.
- **Verification**: Covered in `Batch2Test.testDesignPatterns()` (full happy path + `checkThrows` invalid cancel).

### 140. TokenBucketRateLimiter

- **Source**: [`TokenBucketRateLimiter.java`](../../programs/designpatterns/TokenBucketRateLimiter.java)
- **Architecture & Responsibility**: Thread-safe fractional Token Bucket rate limiter with continuous lazy refill on demand.
- **API Contract**:
  - `public TokenBucketRateLimiter(int capacity, double tokensPerSecond)`
  - `public TokenBucketRateLimiter(int capacity, double tokensPerSecond, LongSupplier nanoClock)`
  - `public synchronized boolean tryAcquire()`, `public synchronized double availableTokens()`
- **Algorithm & Design Trade-offs**: Injects `LongSupplier nanoClock` (defaulting to `System::nanoTime`) instead of hardcoding wall clock calls or background refill threads, yielding **zero-sleep deterministic unit testing** and zero background thread overhead (`refill()` advances tokens lazily on access capped at `capacity`).
- **Complexity**: `O(1)` synchronized refill & acquire/query.
- **Invariants & Failure Guards**: Rejects `capacity <= 0`, `tokensPerSecond <= 0`, or `nanoClock == null` via `IllegalArgumentException`; clamps elapsed delta `Math.max(0L, now - lastRefillNanos)` against non-monotonic jumps.
- **Verification**: Covered in `Batch2Test.testDesignPatterns()` using controllable `long[] clock`.
