# Java Algorithms, Data Structures & Programs

[![CI](https://github.com/shobhitkmr1/Java/actions/workflows/ci.yml/badge.svg)](https://github.com/shobhitkmr1/Java/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17%2B%20%7C%2021%20LTS-ED8B00?logo=openjdk&logoColor=white)
![Programs](https://img.shields.io/badge/Programs-150%20Verified-2EA44F)
![License](https://img.shields.io/badge/License-MIT-blue)

A structured collection of **150 modular, unit-tested Java programs** across **15 topic packages** covering number theory, Unicode string processing, arrays, classic algorithms, data structures & OOP, recursion & backtracking, dynamic programming, bit manipulation, trees & graphs, linked lists, intervals, heaps & greedy, matrices, design patterns, and collections/parsing utilities—compatible with **JDK 17+** and validated by GitHub Actions CI.

---

## Architecture Overview

See **[docs/SYSTEM_DESIGN.md](docs/SYSTEM_DESIGN.md)** for the repository architecture, master system design index, complexity guarantees, compile/test workflows, and engineering conventions—plus dedicated per-program system designs for every module under [`docs/system-designs/`](docs/system-designs/).

```mermaid
flowchart TB
    Repo["Java Repository (15 Packages)"] --> Core["Core 5 Packages (50 programs): mathbasics, strings, arrays, algorithms, oopds"]
    Repo --> Ext1["Algorithms 5 Packages (50 programs): recursion, dp, bitmanipulation, treesgraphs, linkedlists"]
    Repo --> Ext2["Applied 5 Packages (50 programs): intervals, heapsgreedy, matrices, designpatterns, collectionsutils"]
    Core --> Suite["test/ProgramSuiteTest.java + Batch1Test & Batch2Test (150-program assertion suite)"]
    Ext1 --> Suite
    Ext2 --> Suite
    Suite --> CI["GitHub Actions CI (JDK 17 & 21)"]
    Design["docs/SYSTEM_DESIGN.md + docs/system-designs/*.md"] -. "150 Per-Program System Designs" .-> Repo
```

---

## Program Catalog (150 Programs)

### 1. Math & Number Theory (`programs/mathbasics/`) — [Package System Design](docs/system-designs/01-mathbasics.md)
| # | Program | Summary | Source | System Design |
| --- | --- | --- | --- | --- |
| 01 | `PrimeChecker` | Trial division primality test & prime enumeration | [`PrimeChecker.java`](programs/mathbasics/PrimeChecker.java) | [Design](docs/system-designs/01-mathbasics.md#1-primechecker) |
| 02 | `FactorialCalculator` | Iterative `BigInteger` factorial without stack overflow | [`FactorialCalculator.java`](programs/mathbasics/FactorialCalculator.java) | [Design](docs/system-designs/01-mathbasics.md#2-factorialcalculator) |
| 03 | `FibonacciGenerator` | Linear-time `BigInteger` Fibonacci terms & sequences | [`FibonacciGenerator.java`](programs/mathbasics/FibonacciGenerator.java) | [Design](docs/system-designs/01-mathbasics.md#3-fibonaccigenerator) |
| 04 | `GcdLcmCalculator` | Euclidean GCD & overflow-safe LCM | [`GcdLcmCalculator.java`](programs/mathbasics/GcdLcmCalculator.java) | [Design](docs/system-designs/01-mathbasics.md#4-gcdlcmcalculator) |
| 05 | `PalindromeNumber` | Half-reversal numeric palindrome check in `O(1)` space | [`PalindromeNumber.java`](programs/mathbasics/PalindromeNumber.java) | [Design](docs/system-designs/01-mathbasics.md#5-palindromenumber) |
| 06 | `ArmstrongNumber` | Narcissistic digit-power sum check | [`ArmstrongNumber.java`](programs/mathbasics/ArmstrongNumber.java) | [Design](docs/system-designs/01-mathbasics.md#6-armstrongnumber) |
| 07 | `LeapYearChecker` | Gregorian calendar leap-year validation | [`LeapYearChecker.java`](programs/mathbasics/LeapYearChecker.java) | [Design](docs/system-designs/01-mathbasics.md#7-leapyearchecker) |
| 08 | `DigitOperations` | Digit counting, digit sum & overflow-checked integer reversal | [`DigitOperations.java`](programs/mathbasics/DigitOperations.java) | [Design](docs/system-designs/01-mathbasics.md#8-digitoperations) |
| 09 | `PowerCalculator` | Fast binary exponentiation (`fastPow`) & modular `modPow` | [`PowerCalculator.java`](programs/mathbasics/PowerCalculator.java) | [Design](docs/system-designs/01-mathbasics.md#9-powercalculator) |
| 10 | `BaseConverter` | Decimal <-> bases `2..16` & binary parsing | [`BaseConverter.java`](programs/mathbasics/BaseConverter.java) | [Design](docs/system-designs/01-mathbasics.md#10-baseconverter) |

### 2. Strings & Text Processing (`programs/strings/`) — [Package System Design](docs/system-designs/02-strings.md)
| # | Program | Summary | Source | System Design |
| --- | --- | --- | --- | --- |
| 11 | `StringReverser` | Unicode code-point safe string reversal | [`StringReverser.java`](programs/strings/StringReverser.java) | [Design](docs/system-designs/02-strings.md#11-stringreverser) |
| 12 | `PalindromeString` | Alphanumeric case-insensitive phrase palindrome check | [`PalindromeString.java`](programs/strings/PalindromeString.java) | [Design](docs/system-designs/02-strings.md#12-palindromestring) |
| 13 | `AnagramChecker` | Code-point frequency-map anagram verification | [`AnagramChecker.java`](programs/strings/AnagramChecker.java) | [Design](docs/system-designs/02-strings.md#13-anagramchecker) |
| 14 | `VowelConsonantCounter` | Vowel, consonant, digit & whitespace analyzer (`TextStats` record) | [`VowelConsonantCounter.java`](programs/strings/VowelConsonantCounter.java) | [Design](docs/system-designs/02-strings.md#14-vowelconsonantcounter) |
| 15 | `WordFrequencyCounter` | Encounter-ordered word frequency counter | [`WordFrequencyCounter.java`](programs/strings/WordFrequencyCounter.java) | [Design](docs/system-designs/02-strings.md#15-wordfrequencycounter) |
| 16 | `FirstNonRepeatingChar` | `O(n)` first unique character finder | [`FirstNonRepeatingChar.java`](programs/strings/FirstNonRepeatingChar.java) | [Design](docs/system-designs/02-strings.md#16-firstnonrepeatingchar) |
| 17 | `TitleCaseFormatter` | Whitespace normalization & Title Case formatter | [`TitleCaseFormatter.java`](programs/strings/TitleCaseFormatter.java) | [Design](docs/system-designs/02-strings.md#17-titlecaseformatter) |
| 18 | `StringCompressor` | Run-length encoding with non-expansion fallback | [`StringCompressor.java`](programs/strings/StringCompressor.java) | [Design](docs/system-designs/02-strings.md#18-stringcompressor) |
| 19 | `BalancedBrackets` | Stack-based validator for `()`, `[]`, `{}` | [`BalancedBrackets.java`](programs/strings/BalancedBrackets.java) | [Design](docs/system-designs/02-strings.md#19-balancedbrackets) |
| 20 | `LongestCommonPrefix` | Vertical-scan longest common prefix finder | [`LongestCommonPrefix.java`](programs/strings/LongestCommonPrefix.java) | [Design](docs/system-designs/02-strings.md#20-longestcommonprefix) |

### 3. Arrays & Matrices (`programs/arrays/`) — [Package System Design](docs/system-designs/03-arrays.md)
| # | Program | Summary | Source | System Design |
| --- | --- | --- | --- | --- |
| 21 | `ArrayMinMax` | Single-pass min/max (`MinMax` record) | [`ArrayMinMax.java`](programs/arrays/ArrayMinMax.java) | [Design](docs/system-designs/03-arrays.md#21-arrayminmax) |
| 22 | `ArrayReverser` | In-place two-pointer array reversal | [`ArrayReverser.java`](programs/arrays/ArrayReverser.java) | [Design](docs/system-designs/03-arrays.md#22-arrayreverser) |
| 23 | `ArrayRotator` | Cyclic right rotation via three-step reversal | [`ArrayRotator.java`](programs/arrays/ArrayRotator.java) | [Design](docs/system-designs/03-arrays.md#23-arrayrotator) |
| 24 | `RemoveDuplicatesSorted` | Sorted-array deduplication returning unique slice | [`RemoveDuplicatesSorted.java`](programs/arrays/RemoveDuplicatesSorted.java) | [Design](docs/system-designs/03-arrays.md#24-removeduplicatessorted) |
| 25 | `SecondLargestFinder` | Single-pass second-largest distinct element (`OptionalInt`) | [`SecondLargestFinder.java`](programs/arrays/SecondLargestFinder.java) | [Design](docs/system-designs/03-arrays.md#25-secondlargestfinder) |
| 26 | `MissingNumberFinder` | `O(n)` XOR missing integer in `[0, n]` | [`MissingNumberFinder.java`](programs/arrays/MissingNumberFinder.java) | [Design](docs/system-designs/03-arrays.md#26-missingnumberfinder) |
| 27 | `TwoSumSolver` | `O(n)` HashMap complement index-pair solver | [`TwoSumSolver.java`](programs/arrays/TwoSumSolver.java) | [Design](docs/system-designs/03-arrays.md#27-twosumsolver) |
| 28 | `MaxSubarrayKadane` | Kadane's maximum contiguous subarray sum | [`MaxSubarrayKadane.java`](programs/arrays/MaxSubarrayKadane.java) | [Design](docs/system-designs/03-arrays.md#28-maxsubarraykadane) |
| 29 | `MatrixOperations` | Rectangular matrix addition & transpose with jagged-row guards | [`MatrixOperations.java`](programs/arrays/MatrixOperations.java) | [Design](docs/system-designs/03-arrays.md#29-matrixoperations) |
| 30 | `MatrixMultiplier` | Dense matrix multiplication with dimension validation | [`MatrixMultiplier.java`](programs/arrays/MatrixMultiplier.java) | [Design](docs/system-designs/03-arrays.md#30-matrixmultiplier) |

### 4. Searching, Sorting & Dynamic Programming (`programs/algorithms/`) — [Package System Design](docs/system-designs/04-algorithms.md)
| # | Program | Summary | Source | System Design |
| --- | --- | --- | --- | --- |
| 31 | `LinearSearch` | Sequential search returning first match index or `-1` | [`LinearSearch.java`](programs/algorithms/LinearSearch.java) | [Design](docs/system-designs/04-algorithms.md#31-linearsearch) |
| 32 | `BinarySearch` | Overflow-safe iterative binary search in `O(log n)` | [`BinarySearch.java`](programs/algorithms/BinarySearch.java) | [Design](docs/system-designs/04-algorithms.md#32-binarysearch) |
| 33 | `BubbleSort` | Early-exit optimized bubble sort | [`BubbleSort.java`](programs/algorithms/BubbleSort.java) | [Design](docs/system-designs/04-algorithms.md#33-bubblesort) |
| 34 | `SelectionSort` | In-place selection sort minimizing swaps | [`SelectionSort.java`](programs/algorithms/SelectionSort.java) | [Design](docs/system-designs/04-algorithms.md#34-selectionsort) |
| 35 | `InsertionSort` | Stable insertion sort | [`InsertionSort.java`](programs/algorithms/InsertionSort.java) | [Design](docs/system-designs/04-algorithms.md#35-insertionsort) |
| 36 | `MergeSort` | Stable `O(n log n)` merge sort | [`MergeSort.java`](programs/algorithms/MergeSort.java) | [Design](docs/system-designs/04-algorithms.md#36-mergesort) |
| 37 | `QuickSort` | In-place quicksort with middle-pivot selection | [`QuickSort.java`](programs/algorithms/QuickSort.java) | [Design](docs/system-designs/04-algorithms.md#37-quicksort) |
| 38 | `SieveOfEratosthenes` | Prime sieve up to `n` in `O(n log log n)` | [`SieveOfEratosthenes.java`](programs/algorithms/SieveOfEratosthenes.java) | [Design](docs/system-designs/04-algorithms.md#38-sieveoferatosthenes) |
| 39 | `CoinChangeDP` | Bottom-up DP minimum coin change solver | [`CoinChangeDP.java`](programs/algorithms/CoinChangeDP.java) | [Design](docs/system-designs/04-algorithms.md#39-coinchangedp) |
| 40 | `SlidingWindowMaxSum` | Fixed-size `k` contiguous subarray max sum | [`SlidingWindowMaxSum.java`](programs/algorithms/SlidingWindowMaxSum.java) | [Design](docs/system-designs/04-algorithms.md#40-slidingwindowmaxsum) |

### 5. Data Structures & OOP (`programs/oopds/`) — [Package System Design](docs/system-designs/05-oopds.md)
| # | Program | Summary | Source | System Design |
| --- | --- | --- | --- | --- |
| 41 | `ArrayStack` | Generic dynamically resizing LIFO stack | [`ArrayStack.java`](programs/oopds/ArrayStack.java) | [Design](docs/system-designs/05-oopds.md#41-arraystack) |
| 42 | `CircularQueue` | Fixed-capacity ring-buffer FIFO queue | [`CircularQueue.java`](programs/oopds/CircularQueue.java) | [Design](docs/system-designs/05-oopds.md#42-circularqueue) |
| 43 | `SinglyLinkedList` | Generic singly linked list with in-place reversal | [`SinglyLinkedList.java`](programs/oopds/SinglyLinkedList.java) | [Design](docs/system-designs/05-oopds.md#43-singlylinkedlist) |
| 44 | `MinHeap` | Binary min-heap priority queue | [`MinHeap.java`](programs/oopds/MinHeap.java) | [Design](docs/system-designs/05-oopds.md#44-minheap) |
| 45 | `BinarySearchTree` | BST with insert, search & sorted in-order traversal | [`BinarySearchTree.java`](programs/oopds/BinarySearchTree.java) | [Design](docs/system-designs/05-oopds.md#45-binarysearchtree) |
| 46 | `LRUCache` | `O(1)` access-ordered `LinkedHashMap` LRU cache | [`LRUCache.java`](programs/oopds/LRUCache.java) | [Design](docs/system-designs/05-oopds.md#46-lrucache) |
| 47 | `TriePrefixTree` | Prefix tree for exact word lookup & prefix queries | [`TriePrefixTree.java`](programs/oopds/TriePrefixTree.java) | [Design](docs/system-designs/05-oopds.md#47-trieprefixtree) |
| 48 | `GraphBFSDFS` | Adjacency-list graph with BFS & DFS traversals | [`GraphBFSDFS.java`](programs/oopds/GraphBFSDFS.java) | [Design](docs/system-designs/05-oopds.md#48-graphbfsdfs) |
| 49 | `BankAccount` | Encapsulated OOP account (`BigDecimal`, overdraft guard & immutable ledger) | [`BankAccount.java`](programs/oopds/BankAccount.java) | [Design](docs/system-designs/05-oopds.md#49-bankaccount) |
| 50 | `ShapeHierarchy` | Polymorphic `Shape` interface (`Circle`, `Rectangle`, `Triangle`) | [`ShapeHierarchy.java`](programs/oopds/ShapeHierarchy.java) | [Design](docs/system-designs/05-oopds.md#50-shapehierarchy) |

### 6. Recursion & Backtracking (`programs/recursion/`) — [Package System Design](docs/system-designs/06-recursion.md)

| # | Class | Description | Source | System Design |
|---|-------|-------------|--------|---------------|
| 51 | `TowerOfHanoi` | Recursive Tower of Hanoi solver recording disk move sequence | [`TowerOfHanoi.java`](programs/recursion/TowerOfHanoi.java) | [Design](docs/system-designs/06-recursion.md#51-towerofhanoi) |
| 52 | `RecursivePalindrome` | Two-pointer recursive palindrome checker | [`RecursivePalindrome.java`](programs/recursion/RecursivePalindrome.java) | [Design](docs/system-designs/06-recursion.md#52-recursivepalindrome) |
| 53 | `RecursiveSumOfDigits` | Recursive digit sum and digital root computation | [`RecursiveSumOfDigits.java`](programs/recursion/RecursiveSumOfDigits.java) | [Design](docs/system-designs/06-recursion.md#53-recursivesumofdigits) |
| 54 | `SubsetGenerator` | Power set (`2^n` subsets) generator via backtracking | [`SubsetGenerator.java`](programs/recursion/SubsetGenerator.java) | [Design](docs/system-designs/06-recursion.md#54-subsetgenerator) |
| 55 | `PermutationGenerator` | Unique permutations generator supporting duplicate inputs | [`PermutationGenerator.java`](programs/recursion/PermutationGenerator.java) | [Design](docs/system-designs/06-recursion.md#55-permutationgenerator) |
| 56 | `ParenthesesGenerator` | Well-formed balanced parentheses generator via backtracking | [`ParenthesesGenerator.java`](programs/recursion/ParenthesesGenerator.java) | [Design](docs/system-designs/06-recursion.md#56-parenthesesgenerator) |
| 57 | `NQueensSolver` | N-Queens backtracking solver with `O(1)` conflict tracking | [`NQueensSolver.java`](programs/recursion/NQueensSolver.java) | [Design](docs/system-designs/06-recursion.md#57-nqueenssolver) |
| 58 | `GridUniquePaths` | Top-down memoized unique grid path counter | [`GridUniquePaths.java`](programs/recursion/GridUniquePaths.java) | [Design](docs/system-designs/06-recursion.md#58-griduniquepaths) |
| 59 | `JosephusSolver` | Josephus elimination circle solver in `O(n)` time, `O(1)` space | [`JosephusSolver.java`](programs/recursion/JosephusSolver.java) | [Design](docs/system-designs/06-recursion.md#59-josephussolver) |
| 60 | `WordSearchGrid` | 4-directional DFS backtracking word search in a 2D character grid | [`WordSearchGrid.java`](programs/recursion/WordSearchGrid.java) | [Design](docs/system-designs/06-recursion.md#60-wordsearchgrid) |

### 7. Dynamic Programming (`programs/dp/`) — [Package System Design](docs/system-designs/07-dp.md)

| # | Class | Description | Source | System Design |
|---|-------|-------------|--------|---------------|
| 61 | `ClimbingStairs` | Distinct stair-climbing combinations in `O(n)` time, `O(1)` space | [`ClimbingStairs.java`](programs/dp/ClimbingStairs.java) | [Design](docs/system-designs/07-dp.md#61-climbingstairs) |
| 62 | `HouseRobber` | Maximum non-adjacent subarray sum in `O(n)` time, `O(1)` space | [`HouseRobber.java`](programs/dp/HouseRobber.java) | [Design](docs/system-designs/07-dp.md#62-houserobber) |
| 63 | `Knapsack01` | 0/1 Knapsack maximum value solver via 1D DP | [`Knapsack01.java`](programs/dp/Knapsack01.java) | [Design](docs/system-designs/07-dp.md#63-knapsack01) |
| 64 | `LongestCommonSubsequence` | LCS length & sequence reconstruction via 2D DP | [`LongestCommonSubsequence.java`](programs/dp/LongestCommonSubsequence.java) | [Design](docs/system-designs/07-dp.md#64-longestcommonsubsequence) |
| 65 | `LongestIncreasingSubseq` | `O(n log n)` patience-sorting LIS length solver | [`LongestIncreasingSubseq.java`](programs/dp/LongestIncreasingSubseq.java) | [Design](docs/system-designs/07-dp.md#65-longestincreasingsubseq) |
| 66 | `EditDistance` | Minimum Levenshtein edit distance (insert, delete, replace) | [`EditDistance.java`](programs/dp/EditDistance.java) | [Design](docs/system-designs/07-dp.md#66-editdistance) |
| 67 | `PartitionEqualSubsetSum` | Subset-sum partition feasibility check via boolean DP | [`PartitionEqualSubsetSum.java`](programs/dp/PartitionEqualSubsetSum.java) | [Design](docs/system-designs/07-dp.md#67-partitionequalsubsetsum) |
| 68 | `UniquePathsWithObstacles` | Obstacle-aware grid path counting DP | [`UniquePathsWithObstacles.java`](programs/dp/UniquePathsWithObstacles.java) | [Design](docs/system-designs/07-dp.md#68-uniquepathswithobstacles) |
| 69 | `RodCutting` | Bottom-up unbounded rod cutting revenue optimization | [`RodCutting.java`](programs/dp/RodCutting.java) | [Design](docs/system-designs/07-dp.md#69-rodcutting) |
| 70 | `MatrixChainOrder` | Interval DP for minimum scalar matrix-chain multiplications | [`MatrixChainOrder.java`](programs/dp/MatrixChainOrder.java) | [Design](docs/system-designs/07-dp.md#70-matrixchainorder) |

### 8. Bit Manipulation (`programs/bitmanipulation/`) — [Package System Design](docs/system-designs/08-bitmanipulation.md)

| # | Class | Description | Source | System Design |
|---|-------|-------------|--------|---------------|
| 71 | `CountSetBits` | Population count using Brian Kernighan's bit-clearing loop | [`CountSetBits.java`](programs/bitmanipulation/CountSetBits.java) | [Design](docs/system-designs/08-bitmanipulation.md#71-countsetbits) |
| 72 | `PowerOfTwoChecker` | `O(1)` bitwise power-of-two and power-of-four checks | [`PowerOfTwoChecker.java`](programs/bitmanipulation/PowerOfTwoChecker.java) | [Design](docs/system-designs/08-bitmanipulation.md#72-poweroftwochecker) |
| 73 | `SingleNumberFinder` | XOR reduction finding the unique unpaired element | [`SingleNumberFinder.java`](programs/bitmanipulation/SingleNumberFinder.java) | [Design](docs/system-designs/08-bitmanipulation.md#73-singlenumberfinder) |
| 74 | `BitSwapper` | `O(1)` 32-bit even/odd bit position swapper | [`BitSwapper.java`](programs/bitmanipulation/BitSwapper.java) | [Design](docs/system-designs/08-bitmanipulation.md#74-bitswapper) |
| 75 | `MissingAndRepeating` | XOR partitioning to locate missing & duplicate values in `1..n` | [`MissingAndRepeating.java`](programs/bitmanipulation/MissingAndRepeating.java) | [Design](docs/system-designs/08-bitmanipulation.md#75-missingandrepeating) |
| 76 | `ReverseBits` | `O(1)` divide-and-conquer 32-bit reversal | [`ReverseBits.java`](programs/bitmanipulation/ReverseBits.java) | [Design](docs/system-designs/08-bitmanipulation.md#76-reversebits) |
| 77 | `BitwiseRangeAnd` | Common prefix shift for inclusive `[left, right]` bitwise AND | [`BitwiseRangeAnd.java`](programs/bitmanipulation/BitwiseRangeAnd.java) | [Design](docs/system-designs/08-bitmanipulation.md#77-bitwiserangeand) |
| 78 | `GrayCodeGenerator` | Reflected binary Gray code generator for `n` bits | [`GrayCodeGenerator.java`](programs/bitmanipulation/GrayCodeGenerator.java) | [Design](docs/system-designs/08-bitmanipulation.md#78-graycodegenerator) |
| 79 | `HammingDistance` | Bitwise population count of differing positions between integers | [`HammingDistance.java`](programs/bitmanipulation/HammingDistance.java) | [Design](docs/system-designs/08-bitmanipulation.md#79-hammingdistance) |
| 80 | `SubsetXorSum` | `O(n)` closed-form sum of subset XOR totals | [`SubsetXorSum.java`](programs/bitmanipulation/SubsetXorSum.java) | [Design](docs/system-designs/08-bitmanipulation.md#80-subsetxorsum) |

### 9. Trees & Graphs (`programs/treesgraphs/`) — [Package System Design](docs/system-designs/09-treesgraphs.md)

| # | Class | Description | Source | System Design |
|---|-------|-------------|--------|---------------|
| 81 | `BinaryTreeHeight` | Maximum depth and total node count of a binary tree | [`BinaryTreeHeight.java`](programs/treesgraphs/BinaryTreeHeight.java) | [Design](docs/system-designs/09-treesgraphs.md#81-binarytreeheight) |
| 82 | `TreeLevelOrder` | Depth-grouped BFS level-order binary tree traversal | [`TreeLevelOrder.java`](programs/treesgraphs/TreeLevelOrder.java) | [Design](docs/system-designs/09-treesgraphs.md#82-treelevelorder) |
| 83 | `LowestCommonAncestor` | Lowest Common Ancestor (LCA) finder in a binary tree | [`LowestCommonAncestor.java`](programs/treesgraphs/LowestCommonAncestor.java) | [Design](docs/system-designs/09-treesgraphs.md#83-lowestcommonancestor) |
| 84 | `InvertBinaryTree` | Recursive mirror inversion of a binary tree | [`InvertBinaryTree.java`](programs/treesgraphs/InvertBinaryTree.java) | [Design](docs/system-designs/09-treesgraphs.md#84-invertbinarytree) |
| 85 | `ValidateBST` | Strict min/max-bounded Binary Search Tree invariant validator | [`ValidateBST.java`](programs/treesgraphs/ValidateBST.java) | [Design](docs/system-designs/09-treesgraphs.md#85-validatebst) |
| 86 | `TopologicalSort` | Kahn's BFS topological ordering for directed acyclic graphs | [`TopologicalSort.java`](programs/treesgraphs/TopologicalSort.java) | [Design](docs/system-designs/09-treesgraphs.md#86-topologicalsort) |
| 87 | `CycleDetectorDirected` | 3-color DFS cycle detection in directed graphs | [`CycleDetectorDirected.java`](programs/treesgraphs/CycleDetectorDirected.java) | [Design](docs/system-designs/09-treesgraphs.md#87-cycledetectordirected) |
| 88 | `ConnectedComponents` | Undirected graph component counting via BFS | [`ConnectedComponents.java`](programs/treesgraphs/ConnectedComponents.java) | [Design](docs/system-designs/09-treesgraphs.md#88-connectedcomponents) |
| 89 | `DijkstraShortestPath` | Min-heap single-source shortest path solver for weighted graphs | [`DijkstraShortestPath.java`](programs/treesgraphs/DijkstraShortestPath.java) | [Design](docs/system-designs/09-treesgraphs.md#89-dijkstrashortestpath) |
| 90 | `DisjointSetUnion` | Union-Find structure with path compression and union by rank | [`DisjointSetUnion.java`](programs/treesgraphs/DisjointSetUnion.java) | [Design](docs/system-designs/09-treesgraphs.md#90-disjointsetunion) |

### 10. Linked Lists (`programs/linkedlists/`) — [Package System Design](docs/system-designs/10-linkedlists.md)

| # | Class | Description | Source | System Design |
|---|-------|-------------|--------|---------------|
| 91 | `LinkedListCycle` | Floyd's slow/fast cycle detection in `O(1)` extra space | [`LinkedListCycle.java`](programs/linkedlists/LinkedListCycle.java) | [Design](docs/system-designs/10-linkedlists.md#91-linkedlistcycle) |
| 92 | `LinkedListMiddle` | Two-pointer middle node lookup for singly linked lists | [`LinkedListMiddle.java`](programs/linkedlists/LinkedListMiddle.java) | [Design](docs/system-designs/10-linkedlists.md#92-linkedlistmiddle) |
| 93 | `MergeSortedLists` | `O(n + m)` merge of two ascending sorted linked lists | [`MergeSortedLists.java`](programs/linkedlists/MergeSortedLists.java) | [Design](docs/system-designs/10-linkedlists.md#93-mergesortedlists) |
| 94 | `RemoveNthFromEnd` | Single-pass gap-pointer removal of n-th node from end | [`RemoveNthFromEnd.java`](programs/linkedlists/RemoveNthFromEnd.java) | [Design](docs/system-designs/10-linkedlists.md#94-removenthfromend) |
| 95 | `PalindromeLinkedList` | `O(n)` time, `O(1)` space linked list palindrome verification | [`PalindromeLinkedList.java`](programs/linkedlists/PalindromeLinkedList.java) | [Design](docs/system-designs/10-linkedlists.md#95-palindromelinkedlist) |
| 96 | `DoublyLinkedList` | Generic doubly linked list with head/tail `O(1)` ops | [`DoublyLinkedList.java`](programs/linkedlists/DoublyLinkedList.java) | [Design](docs/system-designs/10-linkedlists.md#96-doublylinkedlist) |
| 97 | `ReverseKGroup` | In-place `O(1)` space group-of-`k` linked list reversal | [`ReverseKGroup.java`](programs/linkedlists/ReverseKGroup.java) | [Design](docs/system-designs/10-linkedlists.md#97-reversekgroup) |
| 98 | `IntersectionNode` | Dual-pointer intersection detection in `O(n + m)` time | [`IntersectionNode.java`](programs/linkedlists/IntersectionNode.java) | [Design](docs/system-designs/10-linkedlists.md#98-intersectionnode) |
| 99 | `SortLinkedList` | Top-down `O(n log n)` merge sort for singly linked lists | [`SortLinkedList.java`](programs/linkedlists/SortLinkedList.java) | [Design](docs/system-designs/10-linkedlists.md#99-sortlinkedlist) |
| 100 | `AddTwoNumbersList` | Digit-by-digit carry addition of reverse-stored numbers | [`AddTwoNumbersList.java`](programs/linkedlists/AddTwoNumbersList.java) | [Design](docs/system-designs/10-linkedlists.md#100-addtwonumberslist) |

### 11. Intervals & Sweep Line (`programs/intervals/`) — [Package System Design](docs/system-designs/11-intervals.md)

| # | Class | Description | Source | System Design |
|---|-------|-------------|--------|---------------|
| 101 | `MergeIntervals` | `O(n log n)` merging of overlapping `[start, end]` intervals | [`MergeIntervals.java`](programs/intervals/MergeIntervals.java) | [Design](docs/system-designs/11-intervals.md#101-mergeintervals) |
| 102 | `InsertInterval` | Linear-time insertion & merge in sorted disjoint intervals | [`InsertInterval.java`](programs/intervals/InsertInterval.java) | [Design](docs/system-designs/11-intervals.md#102-insertinterval) |
| 103 | `NonOverlappingIntervals` | Greedy minimum removals to eliminate interval overlaps | [`NonOverlappingIntervals.java`](programs/intervals/NonOverlappingIntervals.java) | [Design](docs/system-designs/11-intervals.md#103-nonoverlappingintervals) |
| 104 | `MeetingRooms` | Attendance feasibility check & min rooms via min-heap | [`MeetingRooms.java`](programs/intervals/MeetingRooms.java) | [Design](docs/system-designs/11-intervals.md#104-meetingrooms) |
| 105 | `IntervalIntersection` | Two-pointer intersection of sorted disjoint interval lists | [`IntervalIntersection.java`](programs/intervals/IntervalIntersection.java) | [Design](docs/system-designs/11-intervals.md#105-intervalintersection) |
| 106 | `SummaryRanges` | Compact `"a->b"` range formatter for sorted unique integers | [`SummaryRanges.java`](programs/intervals/SummaryRanges.java) | [Design](docs/system-designs/11-intervals.md#106-summaryranges) |
| 107 | `MinimumArrowsBalloons` | Greedy minimum vertical shots covering balloon intervals | [`MinimumArrowsBalloons.java`](programs/intervals/MinimumArrowsBalloons.java) | [Design](docs/system-designs/11-intervals.md#107-minimumarrowsballoons) |
| 108 | `EmployeeFreeTime` | Shared free-time interval finder across employee schedules | [`EmployeeFreeTime.java`](programs/intervals/EmployeeFreeTime.java) | [Design](docs/system-designs/11-intervals.md#108-employeefreetime) |
| 109 | `CarPoolingCheck` | Sweep-line capacity simulator for route trips | [`CarPoolingCheck.java`](programs/intervals/CarPoolingCheck.java) | [Design](docs/system-designs/11-intervals.md#109-carpoolingcheck) |
| 110 | `CorporateFlightBookings` | 1-indexed prefix difference array seat booking accumulator | [`CorporateFlightBookings.java`](programs/intervals/CorporateFlightBookings.java) | [Design](docs/system-designs/11-intervals.md#110-corporateflightbookings) |

### 12. Heaps & Greedy (`programs/heapsgreedy/`) — [Package System Design](docs/system-designs/12-heapsgreedy.md)

| # | Class | Description | Source | System Design |
|---|-------|-------------|--------|---------------|
| 111 | `KthLargestElement` | `O(n log k)` min-heap selector for k-th largest value | [`KthLargestElement.java`](programs/heapsgreedy/KthLargestElement.java) | [Design](docs/system-designs/12-heapsgreedy.md#111-kthlargestelement) |
| 112 | `TopKFrequentElements` | `O(n)` frequency bucket sort extracting top `k` items | [`TopKFrequentElements.java`](programs/heapsgreedy/TopKFrequentElements.java) | [Design](docs/system-designs/12-heapsgreedy.md#112-topkfrequentelements) |
| 113 | `MedianStream` | Dual-heap running median tracker in `O(log n)` per insert | [`MedianStream.java`](programs/heapsgreedy/MedianStream.java) | [Design](docs/system-designs/12-heapsgreedy.md#113-medianstream) |
| 114 | `TaskScheduler` | Minimum CPU cycles for cooled-down task scheduling | [`TaskScheduler.java`](programs/heapsgreedy/TaskScheduler.java) | [Design](docs/system-designs/12-heapsgreedy.md#114-taskscheduler) |
| 115 | `JumpGameSolver` | `O(n)` greedy reachability & minimum-jump solver | [`JumpGameSolver.java`](programs/heapsgreedy/JumpGameSolver.java) | [Design](docs/system-designs/12-heapsgreedy.md#115-jumpgamesolver) |
| 116 | `GasStationCircuit` | `O(n)` circular gas station tour starting-index solver | [`GasStationCircuit.java`](programs/heapsgreedy/GasStationCircuit.java) | [Design](docs/system-designs/12-heapsgreedy.md#116-gasstationcircuit) |
| 117 | `ActivitySelection` | Earliest-finish-time greedy non-overlapping activity selector | [`ActivitySelection.java`](programs/heapsgreedy/ActivitySelection.java) | [Design](docs/system-designs/12-heapsgreedy.md#117-activityselection) |
| 118 | `FractionalKnapsack` | Greedy value-to-weight ratio knapsack optimizer | [`FractionalKnapsack.java`](programs/heapsgreedy/FractionalKnapsack.java) | [Design](docs/system-designs/12-heapsgreedy.md#118-fractionalknapsack) |
| 119 | `MergeKSortedArrays` | `O(N log k)` min-heap merge of `k` sorted arrays | [`MergeKSortedArrays.java`](programs/heapsgreedy/MergeKSortedArrays.java) | [Design](docs/system-designs/12-heapsgreedy.md#119-mergeksortedarrays) |
| 120 | `CandyDistribution` | Two-pass greedy minimum ratings-weighted candy allocation | [`CandyDistribution.java`](programs/heapsgreedy/CandyDistribution.java) | [Design](docs/system-designs/12-heapsgreedy.md#120-candydistribution) |

### 13. Matrices & Grid BFS (`programs/matrices/`) — [Package System Design](docs/system-designs/13-matrices.md)

| # | Class | Description | Source | System Design |
|---|-------|-------------|--------|---------------|
| 121 | `SpiralMatrix` | Clockwise spiral boundary traversal of an `m x n` matrix | [`SpiralMatrix.java`](programs/matrices/SpiralMatrix.java) | [Design](docs/system-designs/13-matrices.md#121-spiralmatrix) |
| 122 | `RotateMatrix90` | In-place `n x n` matrix 90-degree clockwise rotation | [`RotateMatrix90.java`](programs/matrices/RotateMatrix90.java) | [Design](docs/system-designs/13-matrices.md#122-rotatematrix90) |
| 123 | `SetMatrixZeroes` | `O(1)` auxiliary space zero-propagation across rows/columns | [`SetMatrixZeroes.java`](programs/matrices/SetMatrixZeroes.java) | [Design](docs/system-designs/13-matrices.md#123-setmatrixzeroes) |
| 124 | `SearchSortedMatrix` | `O(m + n)` staircase search in row/col sorted matrices | [`SearchSortedMatrix.java`](programs/matrices/SearchSortedMatrix.java) | [Design](docs/system-designs/13-matrices.md#124-searchsortedmatrix) |
| 125 | `NumberOfIslands` | Iterative 4-directional BFS island counter | [`NumberOfIslands.java`](programs/matrices/NumberOfIslands.java) | [Design](docs/system-designs/13-matrices.md#125-numberofislands) |
| 126 | `FloodFill` | Iterative 4-directional BFS grid flood-fill algorithm | [`FloodFill.java`](programs/matrices/FloodFill.java) | [Design](docs/system-designs/13-matrices.md#126-floodfill) |
| 127 | `RottingOranges` | Multi-source BFS minimum elapsed rotting minutes solver | [`RottingOranges.java`](programs/matrices/RottingOranges.java) | [Design](docs/system-designs/13-matrices.md#127-rottingoranges) |
| 128 | `DiagonalTraverse` | Alternating upward/downward diagonal matrix traversal | [`DiagonalTraverse.java`](programs/matrices/DiagonalTraverse.java) | [Design](docs/system-designs/13-matrices.md#128-diagonaltraverse) |
| 129 | `ValidSudoku` | Single-pass row, column & `3x3` sub-box Sudoku validator | [`ValidSudoku.java`](programs/matrices/ValidSudoku.java) | [Design](docs/system-designs/13-matrices.md#129-validsudoku) |
| 130 | `PascalsTriangle` | Combinatorial Pascal's Triangle generator up to `numRows` | [`PascalsTriangle.java`](programs/matrices/PascalsTriangle.java) | [Design](docs/system-designs/13-matrices.md#130-pascalstriangle) |

### 14. Design Patterns & Concurrency (`programs/designpatterns/`) — [Package System Design](docs/system-designs/14-designpatterns.md)

| # | Class | Description | Source | System Design |
|---|-------|-------------|--------|---------------|
| 131 | `ThreadSafeSingleton` | Initialization-on-demand holder thread-safe Singleton | [`ThreadSafeSingleton.java`](programs/designpatterns/ThreadSafeSingleton.java) | [Design](docs/system-designs/14-designpatterns.md#131-threadsafesingleton) |
| 132 | `PizzaBuilder` | Fluent validated Builder producing immutable `Pizza` orders | [`PizzaBuilder.java`](programs/designpatterns/PizzaBuilder.java) | [Design](docs/system-designs/14-designpatterns.md#132-pizzabuilder) |
| 133 | `NotificationFactory` | Factory pattern dispatching typed email, SMS & push senders | [`NotificationFactory.java`](programs/designpatterns/NotificationFactory.java) | [Design](docs/system-designs/14-designpatterns.md#133-notificationfactory) |
| 134 | `PricingStrategy` | Strategy pattern swapping checkout `BigDecimal` discount policies | [`PricingStrategy.java`](programs/designpatterns/PricingStrategy.java) | [Design](docs/system-designs/14-designpatterns.md#134-pricingstrategy) |
| 135 | `EventObserver` | Typed topic Pub-Sub event bus with subscribe/unsubscribe | [`EventObserver.java`](programs/designpatterns/EventObserver.java) | [Design](docs/system-designs/14-designpatterns.md#135-eventobserver) |
| 136 | `CoffeeDecorator` | Decorator pattern layering beverage add-ons and costs | [`CoffeeDecorator.java`](programs/designpatterns/CoffeeDecorator.java) | [Design](docs/system-designs/14-designpatterns.md#136-coffeedecorator) |
| 137 | `PaymentAdapter` | Adapter bridging a legacy cents gateway to dollar payments | [`PaymentAdapter.java`](programs/designpatterns/PaymentAdapter.java) | [Design](docs/system-designs/14-designpatterns.md#137-paymentadapter) |
| 138 | `CommandHistory` | Command pattern with execute, undo & redo on a text buffer | [`CommandHistory.java`](programs/designpatterns/CommandHistory.java) | [Design](docs/system-designs/14-designpatterns.md#138-commandhistory) |
| 139 | `OrderStateMachine` | Finite State Machine guarding order lifecycle transitions | [`OrderStateMachine.java`](programs/designpatterns/OrderStateMachine.java) | [Design](docs/system-designs/14-designpatterns.md#139-orderstatemachine) |
| 140 | `TokenBucketRateLimiter` | Thread-safe Token Bucket rate limiter with injectable clock | [`TokenBucketRateLimiter.java`](programs/designpatterns/TokenBucketRateLimiter.java) | [Design](docs/system-designs/14-designpatterns.md#140-tokenbucketratelimiter) |

### 15. Collections, Parsing & Date Utilities (`programs/collectionsutils/`) — [Package System Design](docs/system-designs/15-collectionsutils.md)

| # | Class | Description | Source | System Design |
|---|-------|-------------|--------|---------------|
| 141 | `MedianOfTwoSortedArrays` | `O(log(min(m, n)))` binary partition median finder | [`MedianOfTwoSortedArrays.java`](programs/collectionsutils/MedianOfTwoSortedArrays.java) | [Design](docs/system-designs/15-collectionsutils.md#141-medianoftwosortedarrays) |
| 142 | `GroupAnagrams` | Order-preserving anagram grouper via sorted char keys | [`GroupAnagrams.java`](programs/collectionsutils/GroupAnagrams.java) | [Design](docs/system-designs/15-collectionsutils.md#142-groupanagrams) |
| 143 | `SubarraySumEqualsK` | `O(n)` prefix-sum frequency counter for target sum `k` | [`SubarraySumEqualsK.java`](programs/collectionsutils/SubarraySumEqualsK.java) | [Design](docs/system-designs/15-collectionsutils.md#143-subarraysumequalsk) |
| 144 | `LongestConsecutiveSeq` | `O(n)` HashSet sequence length detector | [`LongestConsecutiveSeq.java`](programs/collectionsutils/LongestConsecutiveSeq.java) | [Design](docs/system-designs/15-collectionsutils.md#144-longestconsecutiveseq) |
| 145 | `ValidNumberParser` | Single-pass finite validation for decimal & scientific strings | [`ValidNumberParser.java`](programs/collectionsutils/ValidNumberParser.java) | [Design](docs/system-designs/15-collectionsutils.md#145-validnumberparser) |
| 146 | `RomanNumeralConverter` | Bidirectional Roman numeral parser/formatter (`1..3999`) | [`RomanNumeralConverter.java`](programs/collectionsutils/RomanNumeralConverter.java) | [Design](docs/system-designs/15-collectionsutils.md#146-romannumeralconverter) |
| 147 | `DateIntervalCalculator` | `java.time.LocalDate` business-day & age calculator | [`DateIntervalCalculator.java`](programs/collectionsutils/DateIntervalCalculator.java) | [Design](docs/system-designs/15-collectionsutils.md#147-dateintervalcalculator) |
| 148 | `CsvLineParser` | RFC 4180 single-line CSV parser with quoted escaped fields | [`CsvLineParser.java`](programs/collectionsutils/CsvLineParser.java) | [Design](docs/system-designs/15-collectionsutils.md#148-csvlineparser) |
| 149 | `UrlQueryParser` | UTF-8 multi-value URL query string parser | [`UrlQueryParser.java`](programs/collectionsutils/UrlQueryParser.java) | [Design](docs/system-designs/15-collectionsutils.md#149-urlqueryparser) |
| 150 | `StreamStatistics` | Java Streams summary metrics, category grouping & top-N | [`StreamStatistics.java`](programs/collectionsutils/StreamStatistics.java) | [Design](docs/system-designs/15-collectionsutils.md#150-streamstatistics) |

---

## Getting Started

### Prerequisites

- **JDK 17+** (verified on **Java 21 LTS**; CI targets **JDK 17** and **JDK 21**)

### Compile & Run the Full Test Suite

**Linux / macOS:**
```bash
mkdir -p out
find programs test -name "*.java" > sources.txt
javac --release 17 -Xlint:all -d out @sources.txt
java -ea -cp out ProgramSuiteTest
```

**Windows (PowerShell):**
```powershell
New-Item -ItemType Directory -Force out | Out-Null
$files = Get-ChildItem programs, test -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac --release 17 -Xlint:all -d out $files
java -ea -cp out ProgramSuiteTest
```

### Run Any Program Individually

```bash
java -cp out mathbasics.PrimeChecker 29
java -cp out strings.BalancedBrackets "{[()]}"
java -cp out algorithms.MergeSort
java -cp out oopds.LRUCache
java -cp out recursion.TowerOfHanoi 3
java -cp out dp.Knapsack01
java -cp out bitmanipulation.GrayCodeGenerator 3
java -cp out treesgraphs.DijkstraShortestPath
java -cp out designpatterns.OrderStateMachine
java -cp out collectionsutils.RomanNumeralConverter
```

---

## Contributing & License

Contributions are welcome—see [CONTRIBUTING.md](CONTRIBUTING.md).  
Licensed under the [MIT License](LICENSE).
