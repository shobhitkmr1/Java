# System Design & Architecture — Java Programs Repository

This document outlines the package organization, coding standards, algorithmic guarantees, resource/precision safety patterns, and CI verification pipeline for **Java**.

---

## 1. Goals & Engineering Principles

1. **Zero-Build Tooling Compatibility**: Every program compiles directly with standard `javac --release 17 -Xlint:all` without requiring Maven or Gradle wrappers, while cleanly separating all 15 source packages (`mathbasics`, `strings`, `arrays`, `algorithms`, `oopds`, `recursion`, `dp`, `bitmanipulation`, `treesgraphs`, `linkedlists`, `intervals`, `heapsgreedy`, `matrices`, `designpatterns`, `collectionsutils`) from modular tests (`test/ProgramSuiteTest.java`, `test/Batch1Test.java`, `test/Batch2Test.java`, `test/TestAssert.java`).
2. **Pure Testable APIs + Runnable Entry Points**: Each file exposes static helper methods or encapsulated OOP types alongside a deterministic `main(String[] args)` driver so every module can be executed standalone or verified via automated unit assertions.
3. **Clean Repository Hygiene**: Excludes compiled `.class` artifacts (`out/`), IntelliJ metadata (`.idea/`, `*.iml`), and temporary argfiles (`sources.txt`) via `.gitignore`.

---

## 2. Package & Dependency Architecture

```mermaid
flowchart TB
    subgraph CorePackages["Core Foundation Packages (50 Classes)"]
        M["mathbasics (10 Number Theory)"]
        S["strings (10 String Processing)"]
        A["arrays (10 Array & Matrix)"]
        AL["algorithms (10 Search/Sort/DP)"]
        O["oopds (10 Data Structures & OOP)"]
    end

    subgraph ExtendedPackages["Extended Algorithms & Patterns (100 Classes)"]
        R["recursion (10 Backtracking)"]
        DP["dp (10 Dynamic Programming)"]
        BM["bitmanipulation (10 Bitwise)"]
        TG["treesgraphs (10 Trees & Graphs)"]
        LL["linkedlists (10 Linked Lists)"]
        IV["intervals (10 Sweep Line)"]
        HG["heapsgreedy (10 Heaps & Greedy)"]
        MX["matrices (10 Grid & Matrix)"]
        PAT["designpatterns (10 GoF & Concurrency)"]
        CU["collectionsutils (10 Parsing & Stats)"]
    end

    subgraph TestRunner["Modular Verification Layer (java -ea)"]
        TA["test/TestAssert.java (Shared Assertions)"]
        MainTest["test/ProgramSuiteTest.java (Core 50 + Orchestrator)"]
        B1["test/Batch1Test.java (Programs 51-100)"]
        B2["test/Batch2Test.java (Programs 101-150)"]
    end

    CorePackages --> MainTest
    ExtendedPackages --> B1
    ExtendedPackages --> B2
    MainTest --> TA
    B1 --> MainTest
    B2 --> MainTest
```

---

## 3. Safety, Precision & Algorithmic Design

### 3.1 Input Validation & Resource Safety
- **Boundary Guards**: Negative inputs (`FactorialCalculator`, `FibonacciGenerator`, `CoinChangeDP`), invalid triangle dimensions (`ShapeHierarchy`), empty arrays (`ArrayMinMax`, `MaxSubarrayKadane`), and empty stack/queue/heap pops throw explicit standard exceptions (`IllegalArgumentException`, `IllegalStateException`, `EmptyStackException`, `NoSuchElementException`).

### 3.2 Precision & Overflow Prevention
- **Financial Precision**: `BankAccount` uses `BigDecimal` rather than `double` for currency deposits/withdrawals and exposes `Collections.unmodifiableList(ledger)` to prevent external mutation.
- **Overflow Guards**: `BinarySearch` and `MergeSort` compute midpoints via `left + ((right - left) >>> 1)`; `GcdLcmCalculator.lcm` divides before multiplying; `DigitOperations.reverseNumber` checks 32-bit `int` bounds before returning.

### 3.3 Complexity Summary (Selected Algorithms & Data Structures)

| Component | Time Complexity | Space Complexity |
| --- | --- | --- |
| `PrimeChecker.isPrime` | `O(sqrt(n))` | `O(1)` |
| `SieveOfEratosthenes` | `O(n log log n)` | `O(n)` |
| `BinarySearch` | `O(log n)` | `O(1)` |
| `MergeSort` | `O(n log n)` | `O(n)` |
| `QuickSort` | `O(n log n)` avg | `O(log n)` avg stack |
| `CoinChangeDP` | `O(amount * coins)` | `O(amount)` |
| `SlidingWindowMaxSum` | `O(n)` | `O(1)` |
| `ArrayStack` / `CircularQueue` / `LRUCache` | `O(1)` amortized / strict | `O(n)` / `O(capacity)` |
| `MinHeap` | `O(log n)` insert/extract | `O(n)` |
| `TriePrefixTree` | `O(L)` per operation | `O(total chars)` |

---

## 4. CI & Verification Pipeline

```mermaid
flowchart LR
    Trigger["Push / PR to main"] --> Checkout["actions/checkout@v4"]
    Checkout --> Matrix["JDK Matrix (17, 21 - Temurin)"]
    Matrix --> Compile["javac --release 17 -d out"]
    Compile --> Test["java -ea -cp out ProgramSuiteTest"]
    Test --> Smoke["Smoke-run CLI entry points"]
```

- **Modular Test Suite Scaling**: `TestAssert` centralizes `check` and `checkThrows` counters while splitting extended checks across `Batch1Test` (`recursion`, `dp`, `bitmanipulation`, `treesgraphs`, `linkedlists`) and `Batch2Test` (`intervals`, `heapsgreedy`, `matrices`, `designpatterns`, `collectionsutils`), invoked sequentially by `ProgramSuiteTest`.
- **Deterministic Concurrency & State Modeling**: `TokenBucketRateLimiter` supports an injectable monotonic clock alongside `System.nanoTime()` for deterministic unit testing without `Thread.sleep`, and `OrderStateMachine` enforces explicit state transition guards.
- Every push and pull request runs `.github/workflows/ci.yml` across **Temurin JDK 17** and **JDK 21**, verifying zero-warning compilation, all assertions across the 150 programs, and CLI execution of representative entry points.
