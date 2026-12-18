# System Design & Architecture — Java Programs Repository

This document outlines the package organization, coding standards, algorithmic guarantees, resource/precision safety patterns, CI verification pipeline, and **150 individual per-program system design specifications** for **Java**.

> For complete deep-dive per-program architectures, API contracts, invariants, and complexity proofs for every program (`#1`–`#150`), see the **[Package System Design Specifications](#5-per-program-system-design-directory-150-programs)** below.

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

---

## 5. Per-Program System Design Directory (150 Programs)

Every program (`#1` through `#150`) has a dedicated design specification documenting its **architecture & internal types**, **exact Java API contract**, **algorithmic trade-offs**, **time/space bounds**, **boundary & failure guards**, and **unit test coverage**, organized by package under [`docs/system-designs/`](system-designs/):

| # | Package | Range | Design Specification |
|---|---------|-------|----------------------|
| 1 | `programs/mathbasics/` | `#1`–`#10` | [01-mathbasics.md](system-designs/01-mathbasics.md) |
| 2 | `programs/strings/` | `#11`–`#20` | [02-strings.md](system-designs/02-strings.md) |
| 3 | `programs/arrays/` | `#21`–`#30` | [03-arrays.md](system-designs/03-arrays.md) |
| 4 | `programs/algorithms/` | `#31`–`#40` | [04-algorithms.md](system-designs/04-algorithms.md) |
| 5 | `programs/oopds/` | `#41`–`#50` | [05-oopds.md](system-designs/05-oopds.md) |
| 6 | `programs/recursion/` | `#51`–`#60` | [06-recursion.md](system-designs/06-recursion.md) |
| 7 | `programs/dp/` | `#61`–`#70` | [07-dp.md](system-designs/07-dp.md) |
| 8 | `programs/bitmanipulation/` | `#71`–`#80` | [08-bitmanipulation.md](system-designs/08-bitmanipulation.md) |
| 9 | `programs/treesgraphs/` | `#81`–`#90` | [09-treesgraphs.md](system-designs/09-treesgraphs.md) |
| 10 | `programs/linkedlists/` | `#91`–`#100` | [10-linkedlists.md](system-designs/10-linkedlists.md) |
| 11 | `programs/intervals/` | `#101`–`#110` | [11-intervals.md](system-designs/11-intervals.md) |
| 12 | `programs/heapsgreedy/` | `#111`–`#120` | [12-heapsgreedy.md](system-designs/12-heapsgreedy.md) |
| 13 | `programs/matrices/` | `#121`–`#130` | [13-matrices.md](system-designs/13-matrices.md) |
| 14 | `programs/designpatterns/` | `#131`–`#140` | [14-designpatterns.md](system-designs/14-designpatterns.md) |
| 15 | `programs/collectionsutils/` | `#141`–`#150` | [15-collectionsutils.md](system-designs/15-collectionsutils.md) |

### Master Per-Program System Design Index (`#1`–`#150`)

| # | Program | Package | Pattern / Design Focus | System Design |
|---|---------|---------|------------------------|---------------|
| 1 | `PrimeChecker` | `mathbasics` | `6k +/- 1` trial division (`O(sqrt(n))`) | [Spec](system-designs/01-mathbasics.md#1-primechecker) |
| 2 | `FactorialCalculator` | `mathbasics` | Iterative `BigInteger` overflow/stack safety | [Spec](system-designs/01-mathbasics.md#2-factorialcalculator) |
| 3 | `FibonacciGenerator` | `mathbasics` | Two-register `BigInteger` recurrence | [Spec](system-designs/01-mathbasics.md#3-fibonaccigenerator) |
| 4 | `GcdLcmCalculator` | `mathbasics` | Euclidean GCD + divide-first LCM | [Spec](system-designs/01-mathbasics.md#4-gcdlcmcalculator) |
| 5 | `PalindromeNumber` | `mathbasics` | Half-reversal check (`O(1)` space) | [Spec](system-designs/01-mathbasics.md#5-palindromenumber) |
| 6 | `ArmstrongNumber` | `mathbasics` | Log10 digit count + `long` accumulator | [Spec](system-designs/01-mathbasics.md#6-armstrongnumber) |
| 7 | `LeapYearChecker` | `mathbasics` | Gregorian divisibility guard (`O(1)`) | [Spec](system-designs/01-mathbasics.md#7-leapyearchecker) |
| 8 | `DigitOperations` | `mathbasics` | Radix-10 extraction + 32-bit overflow exception | [Spec](system-designs/01-mathbasics.md#8-digitoperations) |
| 9 | `PowerCalculator` | `mathbasics` | Binary exponentiation + `Math.floorMod` | [Spec](system-designs/01-mathbasics.md#9-powercalculator) |
| 10 | `BaseConverter` | `mathbasics` | Widened `long` radix formatter (`2..16`) | [Spec](system-designs/01-mathbasics.md#10-baseconverter) |
| 11 | `StringReverser` | `strings` | Surrogate-safe Unicode code point reversal | [Spec](system-designs/02-strings.md#11-stringreverser) |
| 12 | `PalindromeString` | `strings` | In-place two-pointer alphanumeric filter | [Spec](system-designs/02-strings.md#12-palindromestring) |
| 13 | `AnagramChecker` | `strings` | Unicode code-point frequency subtraction | [Spec](system-designs/02-strings.md#13-anagramchecker) |
| 14 | `VowelConsonantCounter` | `strings` | Single-pass classifier returning `TextStats` record | [Spec](system-designs/02-strings.md#14-vowelconsonantcounter) |
| 15 | `WordFrequencyCounter` | `strings` | `Locale.ROOT` tokenization + `LinkedHashMap` | [Spec](system-designs/02-strings.md#15-wordfrequencycounter) |
| 16 | `FirstNonRepeatingChar` | `strings` | Two-pass `LinkedHashMap` returning `Optional` | [Spec](system-designs/02-strings.md#16-firstnonrepeatingchar) |
| 17 | `TitleCaseFormatter` | `strings` | Regex space normalization + `Locale.ROOT` casing | [Spec](system-designs/02-strings.md#17-titlecaseformatter) |
| 18 | `StringCompressor` | `strings` | Run-length encoding with non-expansion fallback | [Spec](system-designs/02-strings.md#18-stringcompressor) |
| 19 | `BalancedBrackets` | `strings` | `ArrayDeque` delimiter stack + lookup map | [Spec](system-designs/02-strings.md#19-balancedbrackets) |
| 20 | `LongestCommonPrefix` | `strings` | Early-exit vertical character scanning | [Spec](system-designs/02-strings.md#20-longestcommonprefix) |
| 21 | `ArrayMinMax` | `arrays` | Single-pass extrema returning `MinMax` record | [Spec](system-designs/03-arrays.md#21-arrayminmax) |
| 22 | `ArrayReverser` | `arrays` | In-place two-pointer swap | [Spec](system-designs/03-arrays.md#22-arrayreverser) |
| 23 | `ArrayRotator` | `arrays` | Three-step reversal + `Math.floorMod` | [Spec](system-designs/03-arrays.md#23-arrayrotator) |
| 24 | `RemoveDuplicatesSorted` | `arrays` | Non-destructive sorted slice deduplication | [Spec](system-designs/03-arrays.md#24-removeduplicatessorted) |
| 25 | `SecondLargestFinder` | `arrays` | Two-register pass returning `OptionalInt` | [Spec](system-designs/03-arrays.md#25-secondlargestfinder) |
| 26 | `MissingNumberFinder` | `arrays` | Overflow-free XOR index/value cancellation | [Spec](system-designs/03-arrays.md#26-missingnumberfinder) |
| 27 | `TwoSumSolver` | `arrays` | Single-pass `HashMap` complement probe | [Spec](system-designs/03-arrays.md#27-twosumsolver) |
| 28 | `MaxSubarrayKadane` | `arrays` | Kadane's 1D recurrence (`O(n)` / `O(1)`) | [Spec](system-designs/03-arrays.md#28-maxsubarraykadane) |
| 29 | `MatrixOperations` | `arrays` | Jagged-row-guarded add & transpose | [Spec](system-designs/03-arrays.md#29-matrixoperations) |
| 30 | `MatrixMultiplier` | `arrays` | Cache-friendly `i-k-j` matrix product | [Spec](system-designs/03-arrays.md#30-matrixmultiplier) |
| 31 | `LinearSearch` | `algorithms` | Unsorted sequential scan (`O(n)`) | [Spec](system-designs/04-algorithms.md#31-linearsearch) |
| 32 | `BinarySearch` | `algorithms` | Overflow-safe `>>> 1` midpoint search | [Spec](system-designs/04-algorithms.md#32-binarysearch) |
| 33 | `BubbleSort` | `algorithms` | Stable swap sort with clean-pass early exit | [Spec](system-designs/04-algorithms.md#33-bubblesort) |
| 34 | `SelectionSort` | `algorithms` | In-place sort minimizing write swaps (`O(n)`) | [Spec](system-designs/04-algorithms.md#34-selectionsort) |
| 35 | `InsertionSort` | `algorithms` | Stable shift insertion optimal for near-sorted arrays | [Spec](system-designs/04-algorithms.md#35-insertionsort) |
| 36 | `MergeSort` | `algorithms` | Single-scratch-buffer stable `O(n log n)` sort | [Spec](system-designs/04-algorithms.md#36-mergesort) |
| 37 | `QuickSort` | `algorithms` | Lomuto partition with middle-pivot mitigation | [Spec](system-designs/04-algorithms.md#37-quicksort) |
| 38 | `SieveOfEratosthenes` | `algorithms` | Prime sieve marking multiples from `p^2` | [Spec](system-designs/04-algorithms.md#38-sieveoferatosthenes) |
| 39 | `CoinChangeDP` | `algorithms` | Unbounded 1D DP (`inf = amount + 1`) | [Spec](system-designs/04-algorithms.md#39-coinchangedp) |
| 40 | `SlidingWindowMaxSum` | `algorithms` | Fixed-`k` differential sliding window | [Spec](system-designs/04-algorithms.md#40-slidingwindowmaxsum) |
| 41 | `ArrayStack` | `oopds` | Doubling `Object[]` LIFO stack with null cleanup | [Spec](system-designs/05-oopds.md#41-arraystack) |
| 42 | `CircularQueue` | `oopds` | Fixed ring buffer FIFO queue | [Spec](system-designs/05-oopds.md#42-circularqueue) |
| 43 | `SinglyLinkedList` | `oopds` | Generic singly linked list with null-safe delete | [Spec](system-designs/05-oopds.md#43-singlylinkedlist) |
| 44 | `MinHeap` | `oopds` | `ArrayList` binary min-heap priority queue | [Spec](system-designs/05-oopds.md#44-minheap) |
| 45 | `BinarySearchTree` | `oopds` | Deduplicating BST with iterative `contains` | [Spec](system-designs/05-oopds.md#45-binarysearchtree) |
| 46 | `LRUCache` | `oopds` | Access-ordered `LinkedHashMap` (`removeEldestEntry`) | [Spec](system-designs/05-oopds.md#46-lrucache) |
| 47 | `TriePrefixTree` | `oopds` | Map-child prefix tree supporting arbitrary `char` | [Spec](system-designs/05-oopds.md#47-trieprefixtree) |
| 48 | `GraphBFSDFS` | `oopds` | `LinkedHashSet` adjacency map + BFS/DFS | [Spec](system-designs/05-oopds.md#48-graphbfsdfs) |
| 49 | `BankAccount` | `oopds` | `BigDecimal` balance + overdraft guard + unmodifiable ledger | [Spec](system-designs/05-oopds.md#49-bankaccount) |
| 50 | `ShapeHierarchy` | `oopds` | `Shape` polymorphism + triangle-inequality validation | [Spec](system-designs/05-oopds.md#50-shapehierarchy) |
| 51 | `TowerOfHanoi` | `recursion` | Recursive move-sequence collector (`2^n - 1` moves) | [Spec](system-designs/06-recursion.md#51-towerofhanoi) |
| 52 | `RecursivePalindrome` | `recursion` | Index-bounded recursion (zero slice allocations) | [Spec](system-designs/06-recursion.md#52-recursivepalindrome) |
| 53 | `RecursiveSumOfDigits` | `recursion` | Recursive digit sum & digital root reducer | [Spec](system-designs/06-recursion.md#53-recursivesumofdigits) |
| 54 | `SubsetGenerator` | `recursion` | Index-advancing power set backtracking (`2^n`) | [Spec](system-designs/06-recursion.md#54-subsetgenerator) |
| 55 | `PermutationGenerator` | `recursion` | Sorted backtracking with duplicate branch pruning | [Spec](system-designs/06-recursion.md#55-permutationgenerator) |
| 56 | `ParenthesesGenerator` | `recursion` | Catalan invariant-preserving backtracking | [Spec](system-designs/06-recursion.md#56-parenthesesgenerator) |
| 57 | `NQueensSolver` | `recursion` | Backtracking with `O(1)` col/diag conflict masks | [Spec](system-designs/06-recursion.md#57-nqueenssolver) |
| 58 | `GridUniquePaths` | `recursion` | Top-down memoized 2D grid path counter (`long`) | [Spec](system-designs/06-recursion.md#58-griduniquepaths) |
| 59 | `JosephusSolver` | `recursion` | Iterative recurrence reduction (`O(n)` / `O(1)`) | [Spec](system-designs/06-recursion.md#59-josephussolver) |
| 60 | `WordSearchGrid` | `recursion` | 4-directional DFS with non-mutating `visited` | [Spec](system-designs/06-recursion.md#60-wordsearchgrid) |
| 61 | `ClimbingStairs` | `dp` | Two-register `long` recurrence (`O(n)` / `O(1)`) | [Spec](system-designs/07-dp.md#61-climbingstairs) |
| 62 | `HouseRobber` | `dp` | Non-adjacent 2-register DP with negative clamp | [Spec](system-designs/07-dp.md#62-houserobber) |
| 63 | `Knapsack01` | `dp` | Reverse-capacity 1D DP (`O(n * capacity)`) | [Spec](system-designs/07-dp.md#63-knapsack01) |
| 64 | `LongestCommonSubsequence` | `dp` | 2D table + backward path reconstruction | [Spec](system-designs/07-dp.md#64-longestcommonsubsequence) |
| 65 | `LongestIncreasingSubseq` | `dp` | Patience tails + `>>> 1` binary search (`O(n log n)`) | [Spec](system-designs/07-dp.md#65-longestincreasingsubseq) |
| 66 | `EditDistance` | `dp` | 2D Levenshtein insert/delete/replace DP | [Spec](system-designs/07-dp.md#66-editdistance) |
| 67 | `PartitionEqualSubsetSum` | `dp` | Parity check + reverse 1D boolean subset DP | [Spec](system-designs/07-dp.md#67-partitionequalsubsetsum) |
| 68 | `UniquePathsWithObstacles` | `dp` | Row-compressed obstacle DP (`O(cols)` space) | [Spec](system-designs/07-dp.md#68-uniquepathswithobstacles) |
| 69 | `RodCutting` | `dp` | Bottom-up unbounded segment revenue DP (`O(n^2)`) | [Spec](system-designs/07-dp.md#69-rodcutting) |
| 70 | `MatrixChainOrder` | `dp` | Bottom-up chain-length interval DP (`O(n^3)`) | [Spec](system-designs/07-dp.md#70-matrixchainorder) |
| 71 | `CountSetBits` | `bitmanipulation` | Brian Kernighan `val &= val - 1` loop | [Spec](system-designs/08-bitmanipulation.md#71-countsetbits) |
| 72 | `PowerOfTwoChecker` | `bitmanipulation` | `O(1)` bit identity + `0x55555555` mask | [Spec](system-designs/08-bitmanipulation.md#72-poweroftwochecker) |
| 73 | `SingleNumberFinder` | `bitmanipulation` | XOR cancellation & `diffBit` dual split | [Spec](system-designs/08-bitmanipulation.md#73-singlenumberfinder) |
| 74 | `BitSwapper` | `bitmanipulation` | Even/odd 32-bit mask & unsigned `>>>` swap | [Spec](system-designs/08-bitmanipulation.md#74-bitswapper) |
| 75 | `MissingAndRepeating` | `bitmanipulation` | Overflow-free XOR bucket partitioning | [Spec](system-designs/08-bitmanipulation.md#75-missingandrepeating) |
| 76 | `ReverseBits` | `bitmanipulation` | 5-stage divide-and-conquer mask butterfly | [Spec](system-designs/08-bitmanipulation.md#76-reversebits) |
| 77 | `BitwiseRangeAnd` | `bitmanipulation` | Common binary prefix shift convergence | [Spec](system-designs/08-bitmanipulation.md#77-bitwiserangeand) |
| 78 | `GrayCodeGenerator` | `bitmanipulation` | Closed-form `i ^ (i >> 1)` with `n <= 20` guard | [Spec](system-designs/08-bitmanipulation.md#78-graycodegenerator) |
| 79 | `HammingDistance` | `bitmanipulation` | `Integer.bitCount(a ^ b)` popcount | [Spec](system-designs/08-bitmanipulation.md#79-hammingdistance) |
| 80 | `SubsetXorSum` | `bitmanipulation` | Combinatorial bit-OR closed form (`O(n)`) | [Spec](system-designs/08-bitmanipulation.md#80-subsetxorsum) |
| 81 | `BinaryTreeHeight` | `treesgraphs` | Self-contained `TreeNode` depth/node DFS | [Spec](system-designs/09-treesgraphs.md#81-binarytreeheight) |
| 82 | `TreeLevelOrder` | `treesgraphs` | Depth-sized `ArrayDeque` BFS grouping | [Spec](system-designs/09-treesgraphs.md#82-treelevelorder) |
| 83 | `LowestCommonAncestor` | `treesgraphs` | Bottom-up reference-equality LCA recursion | [Spec](system-designs/09-treesgraphs.md#83-lowestcommonancestor) |
| 84 | `InvertBinaryTree` | `treesgraphs` | In-place post-order child subtree mirror swap | [Spec](system-designs/09-treesgraphs.md#84-invertbinarytree) |
| 85 | `ValidateBST` | `treesgraphs` | `long`-bounded `(min, max)` BST invariant validator | [Spec](system-designs/09-treesgraphs.md#85-validatebst) |
| 86 | `TopologicalSort` | `treesgraphs` | Kahn's in-degree BFS with cycle exception | [Spec](system-designs/09-treesgraphs.md#86-topologicalsort) |
| 87 | `CycleDetectorDirected` | `treesgraphs` | 3-state coloring DFS cycle detector | [Spec](system-designs/09-treesgraphs.md#87-cycledetectordirected) |
| 88 | `ConnectedComponents` | `treesgraphs` | Iterative BFS component counter | [Spec](system-designs/09-treesgraphs.md#88-connectedcomponents) |
| 89 | `DijkstraShortestPath` | `treesgraphs` | Lazy-deletion `PriorityQueue` (`Edge`/`NodeDist` records) | [Spec](system-designs/09-treesgraphs.md#89-dijkstrashortestpath) |
| 90 | `DisjointSetUnion` | `treesgraphs` | Path compression + rank union (`componentCount`) | [Spec](system-designs/09-treesgraphs.md#90-disjointsetunion) |
| 91 | `LinkedListCycle` | `linkedlists` | Floyd cycle detection in `O(1)` space | [Spec](system-designs/10-linkedlists.md#91-linkedlistcycle) |
| 92 | `LinkedListMiddle` | `linkedlists` | Two-pointer middle locator (`O(1)` space) | [Spec](system-designs/10-linkedlists.md#92-linkedlistmiddle) |
| 93 | `MergeSortedLists` | `linkedlists` | Sentinel-dummy in-place sorted list splice | [Spec](system-designs/10-linkedlists.md#93-mergesortedlists) |
| 94 | `RemoveNthFromEnd` | `linkedlists` | Gap-pointer removal with bounds exception | [Spec](system-designs/10-linkedlists.md#94-removenthfromend) |
| 95 | `PalindromeLinkedList` | `linkedlists` | Half reversal + check + topology restoration | [Spec](system-designs/10-linkedlists.md#95-palindromelinkedlist) |
| 96 | `DoublyLinkedList` | `linkedlists` | Generic doubly linked list (`O(1)` head/tail ops) | [Spec](system-designs/10-linkedlists.md#96-doublylinkedlist) |
| 97 | `ReverseKGroup` | `linkedlists` | Iterative `k`-probe block reversal (`O(1)` space) | [Spec](system-designs/10-linkedlists.md#97-reversekgroup) |
| 98 | `IntersectionNode` | `linkedlists` | Dual-pointer head swap (`O(n + m)` / `O(1)`) | [Spec](system-designs/10-linkedlists.md#98-intersectionnode) |
| 99 | `SortLinkedList` | `linkedlists` | Top-down `O(n log n)` list merge sort | [Spec](system-designs/10-linkedlists.md#99-sortlinkedlist) |
| 100 | `AddTwoNumbersList` | `linkedlists` | Reverse-digit ripple-carry addition stream | [Spec](system-designs/10-linkedlists.md#100-addtwonumberslist) |
| 101 | `MergeIntervals` | `intervals` | Defensive clone + start sort + sweep merge | [Spec](system-designs/11-intervals.md#101-mergeintervals) |
| 102 | `InsertInterval` | `intervals` | 3-phase `O(n)` disjoint insertion & merge | [Spec](system-designs/11-intervals.md#102-insertinterval) |
| 103 | `NonOverlappingIntervals` | `intervals` | End-time sort + greedy keep count | [Spec](system-designs/11-intervals.md#103-nonoverlappingintervals) |
| 104 | `MeetingRooms` | `intervals` | Start-time sort + min-heap earliest room reuse | [Spec](system-designs/11-intervals.md#104-meetingrooms) |
| 105 | `IntervalIntersection` | `intervals` | Two-pointer closed-interval intersection | [Spec](system-designs/11-intervals.md#105-intervalintersection) |
| 106 | `SummaryRanges` | `intervals` | Contiguous integer span formatter (`"a->b"`) | [Spec](system-designs/11-intervals.md#106-summaryranges) |
| 107 | `MinimumArrowsBalloons` | `intervals` | Overflow-safe `comparingInt` end-sort greedy | [Spec](system-designs/11-intervals.md#107-minimumarrowsballoons) |
| 108 | `EmployeeFreeTime` | `intervals` | Multi-schedule flatten + sort + free-gap sweep | [Spec](system-designs/11-intervals.md#108-employeefreetime) |
| 109 | `CarPoolingCheck` | `intervals` | Stop-indexed capacity difference array | [Spec](system-designs/11-intervals.md#109-carpoolingcheck) |
| 110 | `CorporateFlightBookings` | `intervals` | 1-indexed prefix difference booking array | [Spec](system-designs/11-intervals.md#110-corporateflightbookings) |
| 111 | `KthLargestElement` | `heapsgreedy` | Bounded size-`k` min-heap (`O(n log k)` / `O(k)`) | [Spec](system-designs/12-heapsgreedy.md#111-kthlargestelement) |
| 112 | `TopKFrequentElements` | `heapsgreedy` | Frequency bucket list (`List<List<Integer>>`, `O(n)`) | [Spec](system-designs/12-heapsgreedy.md#112-topkfrequentelements) |
| 113 | `MedianStream` | `heapsgreedy` | Dual-heap balanced streaming median | [Spec](system-designs/12-heapsgreedy.md#113-medianstream) |
| 114 | `TaskScheduler` | `heapsgreedy` | `int[26]` cooldown frame math (`O(n)` / `O(1)`) | [Spec](system-designs/12-heapsgreedy.md#114-taskscheduler) |
| 115 | `JumpGameSolver` | `heapsgreedy` | Implicit BFS-horizon linear greedy reachability | [Spec](system-designs/12-heapsgreedy.md#115-jumpgamesolver) |
| 116 | `GasStationCircuit` | `heapsgreedy` | Deficit-reset single-pass circular tour finder | [Spec](system-designs/12-heapsgreedy.md#116-gasstationcircuit) |
| 117 | `ActivitySelection` | `heapsgreedy` | Earliest-finish sort over `Activity` records | [Spec](system-designs/12-heapsgreedy.md#117-activityselection) |
| 118 | `FractionalKnapsack` | `heapsgreedy` | Value/weight greedy ratio over `Item` records | [Spec](system-designs/12-heapsgreedy.md#118-fractionalknapsack) |
| 119 | `MergeKSortedArrays` | `heapsgreedy` | K-way `Entry` record min-heap (`O(N log k)`) | [Spec](system-designs/12-heapsgreedy.md#119-mergeksortedarrays) |
| 120 | `CandyDistribution` | `heapsgreedy` | Decoupled two-pass rating satisfaction (`O(n)`) | [Spec](system-designs/12-heapsgreedy.md#120-candydistribution) |
| 121 | `SpiralMatrix` | `matrices` | Shrinking 4-boundary traversal with overlap guards | [Spec](system-designs/13-matrices.md#121-spiralmatrix) |
| 122 | `RotateMatrix90` | `matrices` | Square validation + transpose + row reverse | [Spec](system-designs/13-matrices.md#122-rotatematrix90) |
| 123 | `SetMatrixZeroes` | `matrices` | Row/col-0 markers + `firstColZero` (`O(1)` space) | [Spec](system-designs/13-matrices.md#123-setmatrixzeroes) |
| 124 | `SearchSortedMatrix` | `matrices` | Top-right staircase search (`O(m + n)`) | [Spec](system-designs/13-matrices.md#124-searchsortedmatrix) |
| 125 | `NumberOfIslands` | `matrices` | Non-destructive iterative BFS + `visited[][]` | [Spec](system-designs/13-matrices.md#125-numberofislands) |
| 126 | `FloodFill` | `matrices` | Early-exit 4-way iterative BFS flood fill | [Spec](system-designs/13-matrices.md#126-floodfill) |
| 127 | `RottingOranges` | `matrices` | Cloned-grid multi-source level BFS timer | [Spec](system-designs/13-matrices.md#127-rottingoranges) |
| 128 | `DiagonalTraverse` | `matrices` | Corner-ordered diagonal zigzag walk | [Spec](system-designs/13-matrices.md#128-diagonaltraverse) |
| 129 | `ValidSudoku` | `matrices` | Single-pass composite-key `HashSet` validator | [Spec](system-designs/13-matrices.md#129-validsudoku) |
| 130 | `PascalsTriangle` | `matrices` | Overflow-free row-additive binomial buildup | [Spec](system-designs/13-matrices.md#130-pascalstriangle) |
| 131 | `ThreadSafeSingleton` | `designpatterns` | Lazy class-holder Singleton + `AtomicLong` | [Spec](system-designs/14-designpatterns.md#131-threadsafesingleton) |
| 132 | `PizzaBuilder` | `designpatterns` | Fluent Builder returning unmodifiable pizza order | [Spec](system-designs/14-designpatterns.md#132-pizzabuilder) |
| 133 | `NotificationFactory` | `designpatterns` | Switch-expression Factory returning `Notifier` | [Spec](system-designs/14-designpatterns.md#133-notificationfactory) |
| 134 | `PricingStrategy` | `designpatterns` | `BigDecimal` functional `DiscountPolicy` Strategy | [Spec](system-designs/14-designpatterns.md#134-pricingstrategy) |
| 135 | `EventObserver` | `designpatterns` | Copy-on-dispatch topic Pub-Sub broker | [Spec](system-designs/14-designpatterns.md#135-eventobserver) |
| 136 | `CoffeeDecorator` | `designpatterns` | Runtime `Beverage` add-on decorator composition | [Spec](system-designs/14-designpatterns.md#136-coffeedecorator) |
| 137 | `PaymentAdapter` | `designpatterns` | Object Adapter bridging dollars to `LegacyGateway` cents | [Spec](system-designs/14-designpatterns.md#137-paymentadapter) |
| 138 | `CommandHistory` | `designpatterns` | Dual-stack Command pattern with redo-clear invariant | [Spec](system-designs/14-designpatterns.md#138-commandhistory) |
| 139 | `OrderStateMachine` | `designpatterns` | Guarded order lifecycle Finite State Machine | [Spec](system-designs/14-designpatterns.md#139-orderstatemachine) |
| 140 | `TokenBucketRateLimiter` | `designpatterns` | Synchronized Token Bucket + injectable `LongSupplier` | [Spec](system-designs/14-designpatterns.md#140-tokenbucketratelimiter) |
| 141 | `MedianOfTwoSortedArrays` | `collectionsutils` | Shorter-array binary partition (`O(log min(m, n))`) | [Spec](system-designs/15-collectionsutils.md#141-medianoftwosortedarrays) |
| 142 | `GroupAnagrams` | `collectionsutils` | `Locale.ROOT` sorted char keys + `LinkedHashMap` | [Spec](system-designs/15-collectionsutils.md#142-groupanagrams) |
| 143 | `SubarraySumEqualsK` | `collectionsutils` | Running prefix-sum count map (`O(n)`) | [Spec](system-designs/15-collectionsutils.md#143-subarraysumequalsk) |
| 144 | `LongestConsecutiveSeq` | `collectionsutils` | `HashSet` lower-bound start scan (`O(n)`) | [Spec](system-designs/15-collectionsutils.md#144-longestconsecutiveseq) |
| 145 | `ValidNumberParser` | `collectionsutils` | Single-pass finite flag decimal/sci validator | [Spec](system-designs/15-collectionsutils.md#145-validnumberparser) |
| 146 | `RomanNumeralConverter` | `collectionsutils` | Subtractive greedy table + lookahead (`1..3999`) | [Spec](system-designs/15-collectionsutils.md#146-romannumeralconverter) |
| 147 | `DateIntervalCalculator` | `collectionsutils` | `LocalDate` weekday counter & `Period` age calc | [Spec](system-designs/15-collectionsutils.md#147-dateintervalcalculator) |
| 148 | `CsvLineParser` | `collectionsutils` | Quote & `""` escape RFC 4180 CSV parser | [Spec](system-designs/15-collectionsutils.md#148-csvlineparser) |
| 149 | `UrlQueryParser` | `collectionsutils` | Ordered multi-value UTF-8 `URLDecoder` query map | [Spec](system-designs/15-collectionsutils.md#149-urlqueryparser) |
| 150 | `StreamStatistics` | `collectionsutils` | Streams `groupingBy` + `summarizingDouble` analytics | [Spec](system-designs/15-collectionsutils.md#150-streamstatistics) |
