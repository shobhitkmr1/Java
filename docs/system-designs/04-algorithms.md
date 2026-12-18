# System Designs — Package 4: Searching, Sorting & Dynamic Programming (`programs/algorithms/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module spans **10 core algorithmic primitives**: linear/binary search, five comparison sorts with distinct stability/memory profiles, prime sieving, minimum coin change DP, and fixed sliding-window optimization.

```mermaid
flowchart LR
    Alg["algorithms Package"] --> Search["Searching: 31. LinearSearch O(n) / 32. BinarySearch O(log n)"]
    Alg --> QuadSort["Quadratic Sorts O(n^2): 33. BubbleSort / 34. SelectionSort / 35. InsertionSort"]
    Alg --> FastSort["Linearithmic Sorts O(n log n): 36. MergeSort (Stable) / 37. QuickSort (In-Place)"]
    Alg --> Opt["Number & Sequence Opt: 38. SieveOfEratosthenes / 39. CoinChangeDP / 40. SlidingWindowMaxSum"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 31 | [`LinearSearch`](#31-linearsearch) | Sequential array scan | `O(n)` | `O(1)` | [`LinearSearch.java`](../../programs/algorithms/LinearSearch.java) |
| 32 | [`BinarySearch`](#32-binarysearch) | Overflow-safe midpoint search | `O(log n)` | `O(1)` | [`BinarySearch.java`](../../programs/algorithms/BinarySearch.java) |
| 33 | [`BubbleSort`](#33-bubblesort) | Stable adjacent swap + early exit | `O(n^2)` / `O(n)` best | `O(1)` | [`BubbleSort.java`](../../programs/algorithms/BubbleSort.java) |
| 34 | [`SelectionSort`](#34-selectionsort) | Minimum-index selection (`O(n)` swaps) | `O(n^2)` | `O(1)` | [`SelectionSort.java`](../../programs/algorithms/SelectionSort.java) |
| 35 | [`InsertionSort`](#35-insertionsort) | Stable backward shift insertion | `O(n^2)` / `O(n)` best | `O(1)` | [`InsertionSort.java`](../../programs/algorithms/InsertionSort.java) |
| 36 | [`MergeSort`](#36-mergesort) | Stable top-down divide & conquer | `O(n log n)` | `O(n)` | [`MergeSort.java`](../../programs/algorithms/MergeSort.java) |
| 37 | [`QuickSort`](#37-quicksort) | Lomuto partition + middle pivot | `O(n log n)` avg | `O(log n)` avg stack | [`QuickSort.java`](../../programs/algorithms/QuickSort.java) |
| 38 | [`SieveOfEratosthenes`](#38-sieveoferatosthenes) | Boolean composite marking from `p^2` | `O(n log log n)` | `O(n)` | [`SieveOfEratosthenes.java`](../../programs/algorithms/SieveOfEratosthenes.java) |
| 39 | [`CoinChangeDP`](#39-coinchangedp) | Bottom-up 1D DP (`inf = amount + 1`) | `O(amount * c)` | `O(amount)` | [`CoinChangeDP.java`](../../programs/algorithms/CoinChangeDP.java) |
| 40 | [`SlidingWindowMaxSum`](#40-slidingwindowmaxsum) | Differential sliding window (`+arr[i]-arr[i-k]`) | `O(n)` | `O(1)` | [`SlidingWindowMaxSum.java`](../../programs/algorithms/SlidingWindowMaxSum.java) |

---

### 31. LinearSearch

- **Source**: [`LinearSearch.java`](../../programs/algorithms/LinearSearch.java)
- **Architecture & Responsibility**: Sequential index lookup for unsorted arrays without sorting preconditions.
- **API Contract**:
  - `public static int search(int[] arr, int target)`
- **Algorithm & Design Trade-offs**: Scans left-to-right and returns the earliest match index or `-1`. Preferred when input is unsorted and queried once.
- **Complexity**: `O(n)` worst-case time, `O(1)` space.
- **Invariants & Failure Guards**: Null input returns `-1` instead of throwing.
- **Verification**: Covered in `ProgramSuiteTest.testAlgorithms()`.

### 32. BinarySearch

- **Source**: [`BinarySearch.java`](../../programs/algorithms/BinarySearch.java)
- **Architecture & Responsibility**: Iterative logarithmic search on ascending sorted arrays.
- **API Contract**:
  - `public static int search(int[] sorted, int target)`
- **Algorithm & Design Trade-offs**: Computes midpoints using `left + ((right - left) >>> 1)` instead of `(left + right) / 2`, eliminating integer overflow for massive arrays while maintaining `O(1)` stack space compared to recursive binary search.
- **Complexity**: `O(log n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Safely returns `-1` for `null` or empty arrays; requires ascending order.
- **Verification**: Covered in `ProgramSuiteTest.testAlgorithms()`.

### 33. BubbleSort

- **Source**: [`BubbleSort.java`](../../programs/algorithms/BubbleSort.java)
- **Architecture & Responsibility**: Stable in-place sort returning the mutated array reference.
- **API Contract**:
  - `public static int[] sort(int[] arr)`
- **Algorithm & Design Trade-offs**: Uses a per-pass `swapped` flag to break early on already-sorted inputs (`O(n)` best case) while preserving relative order of equal keys via strict `>`.
- **Complexity**: `O(n^2)` worst/avg time, `O(n)` best time, `O(1)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` on `null`.
- **Verification**: Covered in `ProgramSuiteTest.testAlgorithms()`.

### 34. SelectionSort

- **Source**: [`SelectionSort.java`](../../programs/algorithms/SelectionSort.java)
- **Architecture & Responsibility**: In-place comparison sort minimizing write operations.
- **API Contract**:
  - `public static int[] sort(int[] arr)`
- **Algorithm & Design Trade-offs**: Performs at most `n - 1` swaps (`if (minIdx != i)`), making it suitable when memory writes are expensive relative to reads. Unstable on equal keys.
- **Complexity**: `O(n^2)` time across all cases, `O(1)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` on `null`.
- **Verification**: Covered in `ProgramSuiteTest.testAlgorithms()`.

### 35. InsertionSort

- **Source**: [`InsertionSort.java`](../../programs/algorithms/InsertionSort.java)
- **Architecture & Responsibility**: Stable in-place sort shifting larger elements right to insert each `key`.
- **API Contract**:
  - `public static int[] sort(int[] arr)`
- **Algorithm & Design Trade-offs**: Outperforms `BubbleSort` and `SelectionSort` on small or nearly sorted arrays with low constant overhead (`O(n + inversions)` time).
- **Complexity**: `O(n^2)` worst case, `O(n)` best case, `O(1)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` on `null`.
- **Verification**: Covered in `ProgramSuiteTest.testAlgorithms()`.

### 36. MergeSort

- **Source**: [`MergeSort.java`](../../programs/algorithms/MergeSort.java)
- **Architecture & Responsibility**: Deterministic `O(n log n)` stable divide-and-conquer sort.
- **API Contract**:
  - `public static int[] sort(int[] arr)`
- **Algorithm & Design Trade-offs**: Pre-allocates a single reusable scratch buffer `temp` once in `sort(arr)` (avoiding `O(n log n)` heap allocations inside recursive calls), copies slices with `System.arraycopy`, uses `temp[i] <= temp[j]` for stability, and computes midpoints via `left + ((right - left) >>> 1)`. Only left-subarray remnants need trailing copy because right remnants are already positioned in `arr`.
- **Complexity**: `O(n log n)` guaranteed time, `O(n)` heap + `O(log n)` stack space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` on `null`; arrays of length `<= 1` return immediately.
- **Verification**: Covered in `ProgramSuiteTest.testAlgorithms()`.

### 37. QuickSort

- **Source**: [`QuickSort.java`](../../programs/algorithms/QuickSort.java)
- **Architecture & Responsibility**: Low-overhead in-place comparison sort using Lomuto partitioning with middle-pivot selection.
- **API Contract**:
  - `public static int[] sort(int[] arr)`
- **Algorithm & Design Trade-offs**: Swaps the middle element `low + ((high - low) >>> 1)` into `high` prior to partitioning, mitigating `O(n^2)` degradation on already-sorted or reverse-sorted inputs compared to naive last-element pivoting.
- **Complexity**: `O(n log n)` average time, `O(n^2)` adversarial worst case; `O(log n)` average stack space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` on `null`; length `<= 1` returns immediately.
- **Verification**: Covered in `ProgramSuiteTest.testAlgorithms()`.

### 38. SieveOfEratosthenes

- **Source**: [`SieveOfEratosthenes.java`](../../programs/algorithms/SieveOfEratosthenes.java)
- **Architecture & Responsibility**: Batch prime generator for dense ranges `[2, n]`.
- **API Contract**:
  - `public static List<Integer> primesUpTo(int n)`
- **Algorithm & Design Trade-offs**: Sieves using a boolean mask where outer loop stops at `p * p <= n` and inner loop starts marking multiples at `p * p` rather than `2 * p`, substantially faster than repeated `PrimeChecker.isPrime` calls across `[2, n]`.
- **Complexity**: `O(n log log n)` time, `O(n)` space.
- **Invariants & Failure Guards**: Inputs `n < 2` cleanly return an empty list.
- **Verification**: Covered in `ProgramSuiteTest.testAlgorithms()` (`primesUpTo(10)`).

### 39. CoinChangeDP

- **Source**: [`CoinChangeDP.java`](../../programs/algorithms/CoinChangeDP.java)
- **Architecture & Responsibility**: Computes minimum coin count required to synthesize exact `amount` under unbounded supply.
- **API Contract**:
  - `public static int minCoins(int[] coins, int amount)`
- **Algorithm & Design Trade-offs**: Uses bottom-up 1D DP `dp[0..amount]` initialized to `inf = amount + 1` (preventing overflow when adding `+ 1` unlike `Integer.MAX_VALUE`). Skips non-positive denominations safely.
- **Complexity**: `O(amount * coins.length)` time, `O(amount)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` for negative `amount`; `amount == 0` returns `0`; null/empty `coins` or unreachable targets (`dp[amount] > amount`) return `-1`.
- **Verification**: Covered in `ProgramSuiteTest.testAlgorithms()` (`{1,2,5}, 11` -> `3`, `{2}, 3` -> `-1`).

### 40. SlidingWindowMaxSum

- **Source**: [`SlidingWindowMaxSum.java`](../../programs/algorithms/SlidingWindowMaxSum.java)
- **Architecture & Responsibility**: Finds the maximum sum over all contiguous windows of fixed length `k`.
- **API Contract**:
  - `public static int maxWindowSum(int[] arr, int k)`
- **Algorithm & Design Trade-offs**: Pre-computes the first `k`-element window, then updates `windowSum += arr[i] - arr[i - k]` in `O(1)` per shift instead of `O(n * k)` nested summation.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` when `arr == null || k <= 0 || k > arr.length`.
- **Verification**: Covered in `ProgramSuiteTest.testAlgorithms()` (`{2, 1, 5, 1, 3, 2}, k=3` -> `9`).
