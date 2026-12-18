# System Design & Architecture — Java Programs Repository

This document outlines the package organization, coding standards, algorithmic guarantees, resource/precision safety patterns, and CI verification pipeline for **Java**.

---

## 1. Goals & Engineering Principles

1. **Zero-Build Tooling Compatibility**: Every program compiles directly with standard `javac --release 17` without requiring Maven or Gradle wrappers, while cleanly separating source packages (`evenorodd`, `mathbasics`, `strings`, `arrays`, `algorithms`, `oopds`) from tests (`test/ProgramSuiteTest.java`).
2. **Pure Testable APIs + Runnable Entry Points**: Each file exposes static helper methods or encapsulated OOP types alongside a deterministic `main(String[] args)` driver so every module can be executed standalone or verified via automated unit assertions.
3. **Clean Repository Hygiene**: Excludes compiled `.class` artifacts (`out/`), IntelliJ metadata (`.idea/`, `*.iml`), and temporary argfiles (`sources.txt`) via `.gitignore`.

---

## 2. Package & Dependency Architecture

```mermaid
flowchart TB
    subgraph Packages["Source Packages"]
        E["evenorodd (EvenOrOdd)"]
        M["mathbasics (10 Number Theory Classes)"]
        S["strings (10 String Processing Classes)"]
        A["arrays (10 Array & Matrix Classes)"]
        AL["algorithms (10 Search/Sort/DP Classes)"]
        O["oopds (10 Data Structures & OOP Classes)"]
    end

    subgraph TestRunner["Verification Layer"]
        Test["test/ProgramSuiteTest.java (java -ea assertions)"]
    end

    E --> Test
    M --> Test
    S --> Test
    A --> Test
    AL --> Test
    O --> Test
```

---

## 3. Safety, Precision & Algorithmic Design

### 3.1 Input Validation & Resource Safety
- **`EvenOrOdd`**: Wraps `Scanner(System.in)` in `try-with-resources` so stdin streams never leak, validates blank/malformed inputs cleanly, and uses `BigInteger` so parity checks work for arbitrarily large integers.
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

- Every push and pull request runs `.github/workflows/ci.yml` across **Temurin JDK 17** and **JDK 21**, verifying compilation, all assertions across the 51 programs, and CLI execution of representative entry points.
