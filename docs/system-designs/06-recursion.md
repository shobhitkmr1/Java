# System Designs — Package 6: Recursion & Backtracking (`programs/recursion/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module implements **10 recursive and backtracking solvers**, spanning state-space search with reversible mutation, duplicate-pruning permutations, memoized top-down DP, `O(1)` diagonal conflict checks, and closed-form mathematical recurrence reduction.

```mermaid
flowchart TB
    Rec["recursion Package"] --> Combinatorial["Combinatorial Search: 54. SubsetGenerator / 55. PermutationGenerator / 56. ParenthesesGenerator"]
    Rec --> Spatial["Grid & Constraint Backtracking: 57. NQueensSolver / 60. WordSearchGrid"]
    Rec --> Structural["Linear / Structural Recursion: 51. TowerOfHanoi / 52. RecursivePalindrome / 53. RecursiveSumOfDigits"]
    Rec --> Optimized["Memoized & Closed-Form Reductions: 58. GridUniquePaths / 59. JosephusSolver"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 51 | [`TowerOfHanoi`](#51-towerofhanoi) | Divide-and-conquer move log | `O(2^n)` | `O(2^n)` move log | [`TowerOfHanoi.java`](../../programs/recursion/TowerOfHanoi.java) |
| 52 | [`RecursivePalindrome`](#52-recursivepalindrome) | Tail-style two-pointer recursion | `O(n)` | `O(n)` stack | [`RecursivePalindrome.java`](../../programs/recursion/RecursivePalindrome.java) |
| 53 | [`RecursiveSumOfDigits`](#53-recursivesumofdigits) | Quotient/modulo recursion | `O(log10 |n|)` | `O(log10 |n|)` stack | [`RecursiveSumOfDigits.java`](../../programs/recursion/RecursiveSumOfDigits.java) |
| 54 | [`SubsetGenerator`](#54-subsetgenerator) | Backtracking power set | `O(n * 2^n)` | `O(n)` recursion + output | [`SubsetGenerator.java`](../../programs/recursion/SubsetGenerator.java) |
| 55 | [`PermutationGenerator`](#55-permutationgenerator) | Sorted backtrack + dupe pruning | `O(n * n!)` | `O(n)` state + output | [`PermutationGenerator.java`](../../programs/recursion/PermutationGenerator.java) |
| 56 | [`ParenthesesGenerator`](#56-parenthesesgenerator) | Constrained Catalan backtracking | `O(4^n / sqrt(n))` | `O(n)` depth + output | [`ParenthesesGenerator.java`](../../programs/recursion/ParenthesesGenerator.java) |
| 57 | [`NQueensSolver`](#57-nqueenssolver) | Backtracking + 3 boolean arrays | `O(N!)` | `O(N)` auxiliary | [`NQueensSolver.java`](../../programs/recursion/NQueensSolver.java) |
| 58 | [`GridUniquePaths`](#58-griduniquepaths) | Top-down 2D memoized DFS | `O(rows * cols)` | `O(rows * cols)` | [`GridUniquePaths.java`](../../programs/recursion/GridUniquePaths.java) |
| 59 | [`JosephusSolver`](#59-josephussolver) | Iterative recurrence reduction | `O(n)` | `O(1)` | [`JosephusSolver.java`](../../programs/recursion/JosephusSolver.java) |
| 60 | [`WordSearchGrid`](#60-wordsearchgrid) | 4-way DFS + reversible `visited` | `O(R * C * 3^L)` | `O(R * C + L)` | [`WordSearchGrid.java`](../../programs/recursion/WordSearchGrid.java) |

---

### 51. TowerOfHanoi

- **Source**: [`TowerOfHanoi.java`](../../programs/recursion/TowerOfHanoi.java)
- **Architecture & Responsibility**: Computes the exact minimum move sequence transferring `disks` pegs from `from` to `to` via auxiliary `aux`.
- **API Contract**:
  - `public static List<String> solve(int disks, char from, char to, char aux)`
- **Algorithm & Design Trade-offs**: Emits `"Move disk N: from -> to"` instructions into a `List<String>` instead of printing directly to `System.out`, decoupling core logic from CLI rendering and making exact sequence length/order unit-testable (`2^n - 1` moves).
- **Complexity**: `O(2^n)` time and `O(2^n)` output list (`O(n)` call stack depth).
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `disks < 0`; `disks == 0` cleanly yields an empty list.
- **Verification**: Covered in `Batch1Test.testRecursion()` (`solve(3, 'A', 'C', 'B').size() == 7`).

### 52. RecursivePalindrome

- **Source**: [`RecursivePalindrome.java`](../../programs/recursion/RecursivePalindrome.java)
- **Architecture & Responsibility**: Case-sensitive exact character palindrome predicate parameterized by `[left, right]` bounds.
- **API Contract**:
  - `public static boolean isPalindrome(String input)`
- **Algorithm & Design Trade-offs**: Passes index offsets `(left + 1, right - 1)` instead of slicing `substring(...)` per call, avoiding `O(n^2)` string allocations.
- **Complexity**: `O(n)` time, `O(n)` recursion stack depth (`O(1)` heap allocations).
- **Invariants & Failure Guards**: Null strings return `false`; empty and single-character strings return `true`.
- **Verification**: Covered in `Batch1Test.testRecursion()`.

### 53. RecursiveSumOfDigits

- **Source**: [`RecursiveSumOfDigits.java`](../../programs/recursion/RecursiveSumOfDigits.java)
- **Architecture & Responsibility**: Computes recursive digit sum and repeated digital root for 64-bit signed numbers.
- **API Contract**:
  - `public static int sumDigits(long n)`
  - `public static int digitalRoot(long n)`
- **Algorithm & Design Trade-offs**: Strips least significant digits via `% 10` and `/ 10` on `Math.abs(n)`, halting `digitalRoot` cleanly once `< 10`.
- **Complexity**: `O(log10 |n|)` time and call stack depth.
- **Invariants & Failure Guards**: Handles negative inputs cleanly via `Math.abs(n)` (`sumDigits(-9875) == 29`).
- **Verification**: Covered in `Batch1Test.testRecursion()`.

### 54. SubsetGenerator

- **Source**: [`SubsetGenerator.java`](../../programs/recursion/SubsetGenerator.java)
- **Architecture & Responsibility**: Enumerates all `2^n` subsets (power set) preserving input order within each subset.
- **API Contract**:
  - `public static List<List<Integer>> generateSubsets(int[] nums)`
- **Algorithm & Design Trade-offs**: Uses index-advancing DFS backtracking with a shared mutable `current` buffer snapshotted via `new ArrayList<>(current)` at every node, rather than `O(n * 2^n)` intermediate list allocations per branch.
- **Complexity**: `O(n * 2^n)` total time and output space; `O(n)` working stack depth.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` when `nums == null`.
- **Verification**: Covered in `Batch1Test.testRecursion()` (`{1, 2, 3}` -> `8` subsets).

### 55. PermutationGenerator

- **Source**: [`PermutationGenerator.java`](../../programs/recursion/PermutationGenerator.java)
- **Architecture & Responsibility**: Generates all unique permutations even when the input array contains duplicate values.
- **API Contract**:
  - `public static List<List<Integer>> permuteUnique(int[] nums)`
- **Algorithm & Design Trade-offs**: Copies and sorts the input array first (`Arrays.copyOf` + `Arrays.sort`), then enforces the tie-breaking pruning rule `if (i > 0 && sorted[i] == sorted[i - 1] && !used[i - 1]) continue;` so duplicate branches are skipped in `O(1)` without hashing entire candidate lists in a `Set`.
- **Complexity**: `O(n * n!)` worst case (fewer with duplicates); `O(n)` `used` + stack space (plus output list).
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `nums == null`. Does not mutate the caller's array.
- **Verification**: Covered in `Batch1Test.testRecursion()` (`{1, 1, 2}` -> `3` unique permutations).

### 56. ParenthesesGenerator

- **Source**: [`ParenthesesGenerator.java`](../../programs/recursion/ParenthesesGenerator.java)
- **Architecture & Responsibility**: Generates all balanced combinations of `pairs` parentheses pairs (`C_n` Catalan count).
- **API Contract**:
  - `public static List<String> generate(int pairs)`
- **Algorithm & Design Trade-offs**: Maintains valid invariants along the search path (`open < max` to append `'('`, `close < open` to append `')'`) using a reusable `StringBuilder`, never generating invalid candidates for post-filtering.
- **Complexity**: `O(4^n / sqrt(n))` (Catalan time and output space); `O(n)` recursion depth.
- **Invariants & Failure Guards**: Negative `pairs` throws `IllegalArgumentException`; `0` returns `[""]`.
- **Verification**: Covered in `Batch1Test.testRecursion()` (`generate(3).size() == 5`).

### 57. NQueensSolver

- **Source**: [`NQueensSolver.java`](../../programs/recursion/NQueensSolver.java)
- **Architecture & Responsibility**: Finds all non-attacking placements of `n` queens on an `n x n` chessboard.
- **API Contract**:
  - `public static List<List<String>> solveNQueens(int n)`
- **Algorithm & Design Trade-offs**: Replaces `O(n)` board scanning on each placement attempt with three `O(1)` lookup bit/boolean masks: `cols[c]`, `diag1[row - c + n]` (main diagonal), and `diag2[row + c]` (anti-diagonal). Only materializes `'Q'`/`'.'` strings when a full solution reaches `row == n`.
- **Complexity**: `O(N!)` search time, `O(N)` working arrays + `O(S * N^2)` output strings.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` for `n <= 0`.
- **Verification**: Covered in `Batch1Test.testRecursion()` (`solveNQueens(4).size() == 2`).

### 58. GridUniquePaths

- **Source**: [`GridUniquePaths.java`](../../programs/recursion/GridUniquePaths.java)
- **Architecture & Responsibility**: Counts unique right/down paths from `(0, 0)` to `(rows - 1, cols - 1)` returning `long`.
- **API Contract**:
  - `public static long countPaths(int rows, int cols)`
- **Algorithm & Design Trade-offs**: Caches overlapping subproblems in `long[][] memo` initialized to `-1L`, collapsing exponential `O(2^(m+n))` recursion down to `O(m * n)` using 64-bit `long` counters to handle larger grids cleanly.
- **Complexity**: `O(rows * cols)` time and `O(rows * cols)` memo/stack space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` when `rows <= 0 || cols <= 0`.
- **Verification**: Covered in `Batch1Test.testRecursion()` (`countPaths(3, 7) == 28L`).

### 59. JosephusSolver

- **Source**: [`JosephusSolver.java`](../../programs/recursion/JosephusSolver.java)
- **Architecture & Responsibility**: Finds the 1-based position of the final survivor when eliminating every `k`-th participant in a circle of `n`.
- **API Contract**:
  - `public static int findSurvivor(int n, int k)`
- **Algorithm & Design Trade-offs**: Converts the Josephus recurrence `J(n, k) = (J(n - 1, k) + k) mod n` into a bottom-up iterative loop starting at `size = 2`, eliminating both circular linked-list `O(nk)` simulation and deep recursion stack risk.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `n <= 0 || k <= 0`.
- **Verification**: Covered in `Batch1Test.testRecursion()` (`findSurvivor(7, 3) == 4`).

### 60. WordSearchGrid

- **Source**: [`WordSearchGrid.java`](../../programs/recursion/WordSearchGrid.java)
- **Architecture & Responsibility**: Searches a 2D character grid for orthogonally contiguous spelling of `word` without reusing cells.
- **API Contract**:
  - `public static boolean exists(char[][] board, String word)`
- **Algorithm & Design Trade-offs**: Tracks active recursion path using a dedicated `boolean[][] visited` matrix (reset on backtrack) rather than mutating the caller's `char[][] board` in-place, preserving input integrity across repeated calls.
- **Complexity**: `O(rows * cols * 3^L)` worst-case search time (`L = word.length()`), `O(rows * cols + L)` visited table and call stack space.
- **Invariants & Failure Guards**: Returns `false` safely when `board == null`, `board.length == 0`, `word == null`, or `word.isEmpty()`.
- **Verification**: Covered in `Batch1Test.testRecursion()` (`"ABCCED"` -> `true`, `"ABCB"` -> `false`).
