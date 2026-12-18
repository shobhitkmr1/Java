# System Designs — Package 3: Arrays & Matrices (`programs/arrays/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module implements **10 foundational array and matrix kernels** featuring two-pointer reversals, `O(1)` space bitwise tricks, hash-indexed pair lookup, Kadane's DP recurrence, and jagged-matrix input validation.

```mermaid
flowchart TB
    Arr["1D int[] Inputs"] --> Scan["Single-Pass Scans: 21. ArrayMinMax / 25. SecondLargestFinder / 26. MissingNumberFinder / 28. MaxSubarrayKadane"]
    Arr --> InPlace["In-Place Mutations & Copy: 22. ArrayReverser / 23. ArrayRotator / 24. RemoveDuplicatesSorted"]
    Arr --> Hash["Hash Lookup: 27. TwoSumSolver"]
    Mat["2D int[][] Inputs"] --> MatOps["Matrix Algebra: 29. MatrixOperations / 30. MatrixMultiplier"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 21 | [`ArrayMinMax`](#21-arrayminmax) | Single-pass min/max + `record` | `O(n)` | `O(1)` | [`ArrayMinMax.java`](../../programs/arrays/ArrayMinMax.java) |
| 22 | [`ArrayReverser`](#22-arrayreverser) | Two-pointer swap | `O(n)` | `O(1)` | [`ArrayReverser.java`](../../programs/arrays/ArrayReverser.java) |
| 23 | [`ArrayRotator`](#23-arrayrotator) | 3-step reversal + `floorMod` | `O(n)` | `O(1)` | [`ArrayRotator.java`](../../programs/arrays/ArrayRotator.java) |
| 24 | [`RemoveDuplicatesSorted`](#24-removeduplicatessorted) | Fast/slow write index on copy | `O(n)` | `O(n)` | [`RemoveDuplicatesSorted.java`](../../programs/arrays/RemoveDuplicatesSorted.java) |
| 25 | [`SecondLargestFinder`](#25-secondlargestfinder) | Two-state single pass (`OptionalInt`) | `O(n)` | `O(1)` | [`SecondLargestFinder.java`](../../programs/arrays/SecondLargestFinder.java) |
| 26 | [`MissingNumberFinder`](#26-missingnumberfinder) | XOR index/value cancellation | `O(n)` | `O(1)` | [`MissingNumberFinder.java`](../../programs/arrays/MissingNumberFinder.java) |
| 27 | [`TwoSumSolver`](#27-twosumsolver) | Single-pass `HashMap` complement | `O(n)` avg | `O(n)` | [`TwoSumSolver.java`](../../programs/arrays/TwoSumSolver.java) |
| 28 | [`MaxSubarrayKadane`](#28-maxsubarraykadane) | Kadane's 1D recurrence | `O(n)` | `O(1)` | [`MaxSubarrayKadane.java`](../../programs/arrays/MaxSubarrayKadane.java) |
| 29 | [`MatrixOperations`](#29-matrixoperations) | Validated rectangular add/transpose | `O(m * n)` | `O(m * n)` | [`MatrixOperations.java`](../../programs/arrays/MatrixOperations.java) |
| 30 | [`MatrixMultiplier`](#30-matrixmultiplier) | Cache-friendly `i-k-j` matmul | `O(m * k * n)` | `O(m * n)` | [`MatrixMultiplier.java`](../../programs/arrays/MatrixMultiplier.java) |

---

### 21. ArrayMinMax

- **Source**: [`ArrayMinMax.java`](../../programs/arrays/ArrayMinMax.java)
- **Architecture & Responsibility**: Computes array minimum and maximum together in a single linear pass, packaged in `MinMax`.
- **API Contract**:
  - `public record MinMax(int min, int max) {}`
  - `public static MinMax findMinMax(int[] values)`
- **Algorithm & Design Trade-offs**: Initializes both bounds to `values[0]` rather than `Integer.MIN_VALUE` / `Integer.MAX_VALUE` and scans once without sorting (`O(n log n)`).
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `values == null || values.length == 0`.
- **Verification**: Covered in `ProgramSuiteTest.testArrays()` (`{4, -9, 22, 0}`).

### 22. ArrayReverser

- **Source**: [`ArrayReverser.java`](../../programs/arrays/ArrayReverser.java)
- **Architecture & Responsibility**: In-place array reversal returning the mutated array reference for fluent composition.
- **API Contract**:
  - `public static int[] reverse(int[] arr)`
- **Algorithm & Design Trade-offs**: Converging left/right pointers swap elements without temporary array allocation.
- **Complexity**: `O(n)` time (`floor(n/2)` swaps), `O(1)` extra space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `arr == null`; empty/single-element arrays are no-ops.
- **Verification**: Covered in `ProgramSuiteTest.testArrays()` (`{1, 2, 3, 4}`).

### 23. ArrayRotator

- **Source**: [`ArrayRotator.java`](../../programs/arrays/ArrayRotator.java)
- **Architecture & Responsibility**: In-place cyclic right rotation supporting arbitrary positive, zero, or negative step offsets.
- **API Contract**:
  - `public static int[] rotateRight(int[] arr, int steps)`
- **Algorithm & Design Trade-offs**: Normalizes shift `k = Math.floorMod(steps, arr.length)` (supporting negative left-rotation shifts cleanly), then reverses `[0..n-1]`, `[0..k-1]`, and `[k..n-1]` using a private `reverseSlice` helper, avoiding `O(n)` auxiliary buffer allocation.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` on `null` array; no-ops cleanly on `arr.length <= 1` or `k == 0`.
- **Verification**: Covered in `ProgramSuiteTest.testArrays()` (`rotateRight({1, 2, 3, 4, 5}, 2)`).

### 24. RemoveDuplicatesSorted

- **Source**: [`RemoveDuplicatesSorted.java`](../../programs/arrays/RemoveDuplicatesSorted.java)
- **Architecture & Responsibility**: Non-destructive sorted-array deduplicator returning a trimmed unique copy.
- **API Contract**:
  - `public static int[] deduplicate(int[] sorted)`
- **Algorithm & Design Trade-offs**: Copies the caller's array (`Arrays.copyOf`) to preserve immutability of caller state, runs fast/slow read/write pointers, and slices with `Arrays.copyOf(work, writeIdx)`.
- **Complexity**: `O(n)` time, `O(n)` space for returned slice.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` for `null` input; empty array returns `new int[0]`.
- **Verification**: Covered in `ProgramSuiteTest.testArrays()` (`{1, 1, 2, 3, 3}` -> `{1, 2, 3}`).

### 25. SecondLargestFinder

- **Source**: [`SecondLargestFinder.java`](../../programs/arrays/SecondLargestFinder.java)
- **Architecture & Responsibility**: Single-pass distinct second-maximum locator using nullable tracked `Integer` slots and `OptionalInt`.
- **API Contract**:
  - `public static OptionalInt findSecondLargest(int[] arr)`
- **Algorithm & Design Trade-offs**: Distinguishes uninitialized slots from valid extreme values (`Integer.MIN_VALUE`) via `Integer` object state rather than sentinel numbers, and strictly enforces `value < largest` when promoting `second` so equal duplicates don't mask a smaller second-largest element.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Returns `OptionalInt.empty()` when `arr == null`, `arr.length < 2`, or all elements are equal (`{5, 5, 5}`).
- **Verification**: Covered in `ProgramSuiteTest.testArrays()` (`{10, 35, 35, 22}`, `{5, 5, 5}`).

### 26. MissingNumberFinder

- **Source**: [`MissingNumberFinder.java`](../../programs/arrays/MissingNumberFinder.java)
- **Architecture & Responsibility**: Finds the single missing number in an unordered array of `n` distinct integers from `[0, n]`.
- **API Contract**:
  - `public static int findMissing(int[] nums)`
- **Algorithm & Design Trade-offs**: Uses XOR cancellation (`xor ^= i ^ nums[i]` seeded with `nums.length`) instead of arithmetic sum `n*(n+1)/2`, avoiding integer overflow cleanly for large `n`.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` when `nums == null`; empty array returns `0`.
- **Verification**: Covered in `ProgramSuiteTest.testArrays()` (`{3, 0, 1}` -> `2`).

### 27. TwoSumSolver

- **Source**: [`TwoSumSolver.java`](../../programs/arrays/TwoSumSolver.java)
- **Architecture & Responsibility**: Locates two distinct indices summing to `target` in linear expected time.
- **API Contract**:
  - `public static int[] twoSum(int[] nums, int target)`
- **Algorithm & Design Trade-offs**: Stores `value -> index` in `HashMap<Integer, Integer>` incrementally while probing `target - nums[i]` prior to inserting `nums[i]`, preventing pairing an element with itself and improving on `O(n^2)` brute force.
- **Complexity**: `O(n)` expected time, `O(n)` map space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `nums == null`; returns empty `int[0]` when no valid pair exists.
- **Verification**: Covered in `ProgramSuiteTest.testArrays()` (`{2, 7, 11, 15}`, target `9`).

### 28. MaxSubarrayKadane

- **Source**: [`MaxSubarrayKadane.java`](../../programs/arrays/MaxSubarrayKadane.java)
- **Architecture & Responsibility**: Computes the maximum non-empty contiguous subarray sum via Kadane's greedy/DP recurrence.
- **API Contract**:
  - `public static int maxSubarraySum(int[] nums)`
- **Algorithm & Design Trade-offs**: Initializes `currentSum = bestSum = nums[0]` (correctly supporting all-negative arrays) and takes `Math.max(nums[i], currentSum + nums[i])` at each step.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Rejects `null` or zero-length arrays with `IllegalArgumentException`.
- **Verification**: Covered in `ProgramSuiteTest.testArrays()` (`{-2, 1, -3, 4, -1, 2, 1, -5, 4}` -> `6`).

### 29. MatrixOperations

- **Source**: [`MatrixOperations.java`](../../programs/arrays/MatrixOperations.java)
- **Architecture & Responsibility**: Performs shape-validated matrix addition and transposition while defending against jagged arrays.
- **API Contract**:
  - `public static int[][] add(int[][] a, int[][] b)`
  - `public static int[][] transpose(int[][] matrix)`
- **Algorithm & Design Trade-offs**: Private `validateMatrix` enforces non-null, non-empty dimensions and uniform row width across all rows before allocating output matrices.
- **Complexity**: `O(rows * cols)` time and space for both `add` and `transpose`.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` on null/empty matrices, jagged rows, or mismatched dimensions in `add`.
- **Verification**: Covered in `ProgramSuiteTest.testArrays()` (`add`, `transpose`).

### 30. MatrixMultiplier

- **Source**: [`MatrixMultiplier.java`](../../programs/arrays/MatrixMultiplier.java)
- **Architecture & Responsibility**: Dense matrix product `A (m x k) * B (k x n) -> C (m x n)`.
- **API Contract**:
  - `public static int[][] multiply(int[][] a, int[][] b)`
- **Algorithm & Design Trade-offs**: Uses `i-k-j` loop order (`int aik = a[i][k]` hoisted in the middle loop) instead of `i-j-k` so inner row reads of `b[k]` and writes to `product[i]` remain sequentially cache-friendly.
- **Complexity**: `O(m * k * n)` time, `O(m * n)` output space.
- **Invariants & Failure Guards**: Rejects null/empty inputs and dimension mismatches (`colsA != b.length`) with `IllegalArgumentException`.
- **Verification**: Covered in `ProgramSuiteTest.testArrays()` (`{{1,2},{3,4}} * {{5,6},{7,8}}`).
