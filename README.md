# Java Algorithms, Data Structures & Programs

[![CI](https://github.com/shobhitkmr1/Java/actions/workflows/ci.yml/badge.svg)](https://github.com/shobhitkmr1/Java/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17%2B%20%7C%2021%20LTS-ED8B00?logo=openjdk&logoColor=white)
![Programs](https://img.shields.io/badge/Programs-50%20Verified-2EA44F)
![License](https://img.shields.io/badge/License-MIT-blue)

A structured collection of **50 modular, unit-tested Java programs** covering core number theory, Unicode string processing, array & matrix operations, searching/sorting/DP algorithms, data structures, and object-oriented design—compatible with **JDK 17+** and validated by GitHub Actions CI.

---

## Architecture Overview

See **[docs/SYSTEM_DESIGN.md](docs/SYSTEM_DESIGN.md)** for package dependency design, complexity guarantees, compile/test workflows, and engineering conventions.

```mermaid
flowchart TB
    Repo["Java Repository"] --> Math["programs/mathbasics/ (10 programs)"]
    Repo --> Str["programs/strings/ (10 programs)"]
    Repo --> Arr["programs/arrays/ (10 programs)"]
    Repo --> Algo["programs/algorithms/ (10 programs)"]
    Repo --> Oop["programs/oopds/ (10 programs)"]
    Math --> Suite["test/ProgramSuiteTest.java (50-program assertion suite)"]
    Str --> Suite
    Arr --> Suite
    Algo --> Suite
    Oop --> Suite
    Suite --> CI["GitHub Actions CI (JDK 17 & 21)"]
```

---

## Program Catalog (50 Programs)

### 1. Math & Number Theory (`programs/mathbasics/`)
| # | Program | Summary | Source |
| --- | --- | --- | --- |
| 01 | `PrimeChecker` | Trial division primality test & prime enumeration | [`PrimeChecker.java`](programs/mathbasics/PrimeChecker.java) |
| 02 | `FactorialCalculator` | Iterative `BigInteger` factorial without stack overflow | [`FactorialCalculator.java`](programs/mathbasics/FactorialCalculator.java) |
| 03 | `FibonacciGenerator` | Linear-time `BigInteger` Fibonacci terms & sequences | [`FibonacciGenerator.java`](programs/mathbasics/FibonacciGenerator.java) |
| 04 | `GcdLcmCalculator` | Euclidean GCD & overflow-safe LCM | [`GcdLcmCalculator.java`](programs/mathbasics/GcdLcmCalculator.java) |
| 05 | `PalindromeNumber` | Half-reversal numeric palindrome check in `O(1)` space | [`PalindromeNumber.java`](programs/mathbasics/PalindromeNumber.java) |
| 06 | `ArmstrongNumber` | Narcissistic digit-power sum check | [`ArmstrongNumber.java`](programs/mathbasics/ArmstrongNumber.java) |
| 07 | `LeapYearChecker` | Gregorian calendar leap-year validation | [`LeapYearChecker.java`](programs/mathbasics/LeapYearChecker.java) |
| 08 | `DigitOperations` | Digit counting, digit sum & overflow-checked integer reversal | [`DigitOperations.java`](programs/mathbasics/DigitOperations.java) |
| 09 | `PowerCalculator` | Fast binary exponentiation (`fastPow`) & modular `modPow` | [`PowerCalculator.java`](programs/mathbasics/PowerCalculator.java) |
| 10 | `BaseConverter` | Decimal <-> bases `2..16` & binary parsing | [`BaseConverter.java`](programs/mathbasics/BaseConverter.java) |

### 2. Strings & Text Processing (`programs/strings/`)
| # | Program | Summary | Source |
| --- | --- | --- | --- |
| 11 | `StringReverser` | Unicode code-point safe string reversal | [`StringReverser.java`](programs/strings/StringReverser.java) |
| 12 | `PalindromeString` | Alphanumeric case-insensitive phrase palindrome check | [`PalindromeString.java`](programs/strings/PalindromeString.java) |
| 13 | `AnagramChecker` | Code-point frequency-map anagram verification | [`AnagramChecker.java`](programs/strings/AnagramChecker.java) |
| 14 | `VowelConsonantCounter` | Vowel, consonant, digit & whitespace analyzer (`TextStats` record) | [`VowelConsonantCounter.java`](programs/strings/VowelConsonantCounter.java) |
| 15 | `WordFrequencyCounter` | Encounter-ordered word frequency counter | [`WordFrequencyCounter.java`](programs/strings/WordFrequencyCounter.java) |
| 16 | `FirstNonRepeatingChar` | `O(n)` first unique character finder | [`FirstNonRepeatingChar.java`](programs/strings/FirstNonRepeatingChar.java) |
| 17 | `TitleCaseFormatter` | Whitespace normalization & Title Case formatter | [`TitleCaseFormatter.java`](programs/strings/TitleCaseFormatter.java) |
| 18 | `StringCompressor` | Run-length encoding with non-expansion fallback | [`StringCompressor.java`](programs/strings/StringCompressor.java) |
| 19 | `BalancedBrackets` | Stack-based validator for `()`, `[]`, `{}` | [`BalancedBrackets.java`](programs/strings/BalancedBrackets.java) |
| 20 | `LongestCommonPrefix` | Vertical-scan longest common prefix finder | [`LongestCommonPrefix.java`](programs/strings/LongestCommonPrefix.java) |

### 3. Arrays & Matrices (`programs/arrays/`)
| # | Program | Summary | Source |
| --- | --- | --- | --- |
| 21 | `ArrayMinMax` | Single-pass min/max (`MinMax` record) | [`ArrayMinMax.java`](programs/arrays/ArrayMinMax.java) |
| 22 | `ArrayReverser` | In-place two-pointer array reversal | [`ArrayReverser.java`](programs/arrays/ArrayReverser.java) |
| 23 | `ArrayRotator` | Cyclic right rotation via three-step reversal | [`ArrayRotator.java`](programs/arrays/ArrayRotator.java) |
| 24 | `RemoveDuplicatesSorted` | Sorted-array deduplication returning unique slice | [`RemoveDuplicatesSorted.java`](programs/arrays/RemoveDuplicatesSorted.java) |
| 25 | `SecondLargestFinder` | Single-pass second-largest distinct element (`OptionalInt`) | [`SecondLargestFinder.java`](programs/arrays/SecondLargestFinder.java) |
| 26 | `MissingNumberFinder` | `O(n)` XOR missing integer in `[0, n]` | [`MissingNumberFinder.java`](programs/arrays/MissingNumberFinder.java) |
| 27 | `TwoSumSolver` | `O(n)` HashMap complement index-pair solver | [`TwoSumSolver.java`](programs/arrays/TwoSumSolver.java) |
| 28 | `MaxSubarrayKadane` | Kadane's maximum contiguous subarray sum | [`MaxSubarrayKadane.java`](programs/arrays/MaxSubarrayKadane.java) |
| 29 | `MatrixOperations` | Rectangular matrix addition & transpose with jagged-row guards | [`MatrixOperations.java`](programs/arrays/MatrixOperations.java) |
| 30 | `MatrixMultiplier` | Dense matrix multiplication with dimension validation | [`MatrixMultiplier.java`](programs/arrays/MatrixMultiplier.java) |

### 4. Searching, Sorting & Dynamic Programming (`programs/algorithms/`)
| # | Program | Summary | Source |
| --- | --- | --- | --- |
| 31 | `LinearSearch` | Sequential search returning first match index or `-1` | [`LinearSearch.java`](programs/algorithms/LinearSearch.java) |
| 32 | `BinarySearch` | Overflow-safe iterative binary search in `O(log n)` | [`BinarySearch.java`](programs/algorithms/BinarySearch.java) |
| 33 | `BubbleSort` | Early-exit optimized bubble sort | [`BubbleSort.java`](programs/algorithms/BubbleSort.java) |
| 34 | `SelectionSort` | In-place selection sort minimizing swaps | [`SelectionSort.java`](programs/algorithms/SelectionSort.java) |
| 35 | `InsertionSort` | Stable insertion sort | [`InsertionSort.java`](programs/algorithms/InsertionSort.java) |
| 36 | `MergeSort` | Stable `O(n log n)` merge sort | [`MergeSort.java`](programs/algorithms/MergeSort.java) |
| 37 | `QuickSort` | In-place quicksort with middle-pivot selection | [`QuickSort.java`](programs/algorithms/QuickSort.java) |
| 38 | `SieveOfEratosthenes` | Prime sieve up to `n` in `O(n log log n)` | [`SieveOfEratosthenes.java`](programs/algorithms/SieveOfEratosthenes.java) |
| 39 | `CoinChangeDP` | Bottom-up DP minimum coin change solver | [`CoinChangeDP.java`](programs/algorithms/CoinChangeDP.java) |
| 40 | `SlidingWindowMaxSum` | Fixed-size `k` contiguous subarray max sum | [`SlidingWindowMaxSum.java`](programs/algorithms/SlidingWindowMaxSum.java) |

### 5. Data Structures & OOP (`programs/oopds/`)
| # | Program | Summary | Source |
| --- | --- | --- | --- |
| 41 | `ArrayStack` | Generic dynamically resizing LIFO stack | [`ArrayStack.java`](programs/oopds/ArrayStack.java) |
| 42 | `CircularQueue` | Fixed-capacity ring-buffer FIFO queue | [`CircularQueue.java`](programs/oopds/CircularQueue.java) |
| 43 | `SinglyLinkedList` | Generic singly linked list with in-place reversal | [`SinglyLinkedList.java`](programs/oopds/SinglyLinkedList.java) |
| 44 | `MinHeap` | Binary min-heap priority queue | [`MinHeap.java`](programs/oopds/MinHeap.java) |
| 45 | `BinarySearchTree` | BST with insert, search & sorted in-order traversal | [`BinarySearchTree.java`](programs/oopds/BinarySearchTree.java) |
| 46 | `LRUCache` | `O(1)` access-ordered `LinkedHashMap` LRU cache | [`LRUCache.java`](programs/oopds/LRUCache.java) |
| 47 | `TriePrefixTree` | Prefix tree for exact word lookup & prefix queries | [`TriePrefixTree.java`](programs/oopds/TriePrefixTree.java) |
| 48 | `GraphBFSDFS` | Adjacency-list graph with BFS & DFS traversals | [`GraphBFSDFS.java`](programs/oopds/GraphBFSDFS.java) |
| 49 | `BankAccount` | Encapsulated OOP account (`BigDecimal`, overdraft guard & immutable ledger) | [`BankAccount.java`](programs/oopds/BankAccount.java) |
| 50 | `ShapeHierarchy` | Polymorphic `Shape` interface (`Circle`, `Rectangle`, `Triangle`) | [`ShapeHierarchy.java`](programs/oopds/ShapeHierarchy.java) |

---

## Getting Started

### Prerequisites

- **JDK 17+** (verified on **Java 21 LTS**; CI targets **JDK 17** and **JDK 21**)

### Compile & Run the Full Test Suite

**Linux / macOS:**
```bash
mkdir -p out
find programs test -name "*.java" > sources.txt
javac --release 17 -d out @sources.txt
java -ea -cp out ProgramSuiteTest
```

**Windows (PowerShell):**
```powershell
New-Item -ItemType Directory -Force out | Out-Null
$files = Get-ChildItem programs, test -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac --release 17 -d out $files
java -ea -cp out ProgramSuiteTest
```

### Run Any Program Individually

```bash
java -cp out mathbasics.PrimeChecker 29
java -cp out strings.BalancedBrackets "{[()]}"
java -cp out algorithms.MergeSort
java -cp out oopds.LRUCache
```

---

## Contributing & License

Contributions are welcome—see [CONTRIBUTING.md](CONTRIBUTING.md).  
Licensed under the [MIT License](LICENSE).
